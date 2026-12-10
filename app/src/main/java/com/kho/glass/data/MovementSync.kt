package com.kho.glass.data

import android.content.Context
import android.net.Uri
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.IOException

data class SyncedMovement(
    val id: String,
    val productName: String,
    val unitName: String,
    val unitType: String,
    val type: String,
    val quantityDelta: Double,
    val happenedAt: Long
)

data class SyncApplyResult(
    val applied: Int = 0,
    val skipped: Int = 0,
    val unmatched: Int = 0
)

data class SyncMissingUnit(
    val productName: String,
    val unitName: String,
    val unitType: String
)

data class SyncImportRequest(
    val entries: List<SyncedMovement>,
    val missingUnits: List<SyncMissingUnit>,
    val prices: List<SyncedSellPrice> = emptyList(),
    val orders: List<SyncedSalesOrder> = emptyList(),
    val windowDays: Int = MovementSync.DEFAULT_WINDOW_DAYS
)

data class SyncedSellPrice(
    val productName: String,
    val unitName: String,
    val sellPrice: Long
)

data class SyncFileData(
    val movements: List<SyncedMovement>,
    val prices: List<SyncedSellPrice>,
    val orders: List<SyncedSalesOrder> = emptyList(),
    val windowDays: Int = MovementSync.DEFAULT_WINDOW_DAYS
)

data class SyncedSalesLine(
    val id: String,
    val productName: String,
    val unitName: String,
    val quantity: Double,
    val unitPrice: Long,
    val lineTotal: Long,
    val position: Int,
    val productDeleted: Boolean
)

data class SyncedPayment(
    val id: String,
    val amount: Long,
    val happenedAt: Long,
    val kind: String
)

data class SyncedSalesOrder(
    val id: String,
    val customerName: String,
    val createdAt: Long,
    val completedAt: Long?,
    val status: String,
    val totalAmount: Long,
    val paidAmount: Long,
    val refundPending: Long,
    val lines: List<SyncedSalesLine>,
    val payments: List<SyncedPayment>
)

object MovementSync {
    const val MIME_TYPE = "application/json"
    const val MOVEMENT_PREFIX = "SYNC_"
    const val DEFAULT_WINDOW_DAYS = 30
    fun windowMillis(days: Int): Long = days.coerceIn(1, 3650) * 24L * 60L * 60L * 1000L

    // File-only product lifecycle markers carry no quantity delta. Stock
    // archive bookkeeping stays local; importing HIDE/RESTORE moves the
    // receiving product's current stock into or out of its archived balance.
    val PRODUCT_ACTION_TYPES = setOf("FILE_HIDE_PRODUCT", "FILE_RESTORE_PRODUCT", "FILE_DELETE_PRODUCT")
    val SYNCABLE_TYPES = setOf(
        "OPENING", "RECEIVE", "SALE", "CANCEL_SALE", "RESTORE",
        "PARTIAL_HIDE", "PARTIAL_RESTORE", "PARTIAL_DELETE"
    ) +
        PRODUCT_ACTION_TYPES

    private const val MANIFEST_VERSION = 1
    private const val MAX_MOVEMENTS = 20_000
    private const val MAX_FILE_BYTES = 8 * 1024 * 1024

    fun write(
        context: Context,
        destination: Uri,
        movements: List<SyncedMovement>,
        prices: List<SyncedSellPrice> = emptyList(),
        orders: List<SyncedSalesOrder> = emptyList(),
        windowDays: Int = DEFAULT_WINDOW_DAYS
    ) {
        val manifest = JSONObject()
            .put("formatVersion", MANIFEST_VERSION)
            .put("windowDays", windowDays.coerceIn(1, 3650))
            .put("exportedAt", System.currentTimeMillis())
        val array = JSONArray()
        movements.forEach { movement ->
            array.put(
                JSONObject()
                    .put("id", movement.id)
                    .put("product", movement.productName)
                    .put("unit", movement.unitName)
                    .put("unitType", movement.unitType)
                    .put("type", movement.type)
                    .put("delta", movement.quantityDelta)
                    .put("at", movement.happenedAt)
            )
        }
        manifest.put("movements", array)
        val priceArray = JSONArray()
        prices.forEach { price ->
            priceArray.put(
                JSONObject()
                    .put("product", price.productName)
                    .put("unit", price.unitName)
                    .put("sellPrice", price.sellPrice)
            )
        }
        manifest.put("prices", priceArray)
        val ordersArray = JSONArray()
        orders.forEach { order ->
            val lines = JSONArray()
            order.lines.forEach { line ->
                lines.put(
                    JSONObject()
                        .put("id", line.id)
                        .put("product", line.productName)
                        .put("unit", line.unitName)
                        .put("quantity", line.quantity)
                        .put("unitPrice", line.unitPrice)
                        .put("lineTotal", line.lineTotal)
                        .put("position", line.position)
                        .put("productDeleted", line.productDeleted)
                )
            }
            val payments = JSONArray()
            order.payments.forEach { payment ->
                payments.put(
                    JSONObject()
                        .put("id", payment.id)
                        .put("amount", payment.amount)
                        .put("at", payment.happenedAt)
                        .put("kind", payment.kind)
                )
            }
            ordersArray.put(
                JSONObject()
                    .put("id", order.id)
                    .put("customer", order.customerName)
                    .put("createdAt", order.createdAt)
                    .put("completedAt", order.completedAt ?: JSONObject.NULL)
                    .put("status", order.status)
                    .put("totalAmount", order.totalAmount)
                    .put("paidAmount", order.paidAmount)
                    .put("refundPending", order.refundPending)
                    .put("lines", lines)
                    .put("payments", payments)
            )
        }
        manifest.put("orders", ordersArray)
        val output = context.contentResolver.openOutputStream(destination, "w")
            ?: throw IOException("Không mở được tệp đồng bộ để ghi.")
        output.buffered().use { it.write(manifest.toString().toByteArray(Charsets.UTF_8)) }
    }

    fun read(context: Context, source: Uri): SyncFileData {
        val input = context.contentResolver.openInputStream(source)
            ?: throw IOException("Không mở được tệp đồng bộ.")
        val bytes = ByteArrayOutputStream()
        input.buffered().use { stream ->
            val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
            while (true) {
                val count = stream.read(buffer)
                if (count < 0) break
                if (bytes.size() + count > MAX_FILE_BYTES) {
                    throw IOException("Tệp đồng bộ vượt quá giới hạn dung lượng.")
                }
                bytes.write(buffer, 0, count)
            }
        }
        val manifest = try {
            JSONObject(String(bytes.toByteArray(), Charsets.UTF_8))
        } catch (failure: JSONException) {
            throw IOException("Tệp đồng bộ không đúng định dạng.", failure)
        }
        require(manifest.optInt("formatVersion") == MANIFEST_VERSION) {
            "Phiên bản tệp đồng bộ không được hỗ trợ."
        }
        val movements = manifest.optJSONArray("movements")
            ?: throw IOException("Tệp đồng bộ thiếu danh sách thay đổi.")
        require(movements.length() <= MAX_MOVEMENTS) {
            "Tệp đồng bộ có quá nhiều thay đổi."
        }
        val parsed = mutableListOf<SyncedMovement>()
        for (index in 0 until movements.length()) {
            val item = movements.optJSONObject(index)
                ?: throw IOException("Tệp đồng bộ có mục không hợp lệ.")
            val id = item.optString("id").trim()
            val productName = item.optString("product").trim()
            val unitName = item.optString("unit").trim()
            val unitType = item.optString("unitType").trim()
            val type = item.optString("type").trim()
            val delta = item.optDouble("delta", Double.NaN)
            val happenedAt = item.optLong("at", 0L)
            require(id.isNotBlank() && productName.isNotBlank() && unitName.isNotBlank() && type.isNotBlank()) {
                "Tệp đồng bộ có thay đổi thiếu thông tin."
            }
            require(delta.isFinite() && happenedAt > 0L) {
                "Tệp đồng bộ có thay đổi không hợp lệ."
            }
            require(unitType in setOf("PIECE", "WEIGHT", "OTHER")) {
                "Tệp đồng bộ có đơn vị không hợp lệ."
            }
            parsed += SyncedMovement(id, productName, unitName, unitType, type, delta, happenedAt)
        }
        val prices = mutableListOf<SyncedSellPrice>()
        manifest.optJSONArray("prices")?.let { priceArray ->
            require(priceArray.length() <= MAX_MOVEMENTS) { "Tệp đồng bộ có quá nhiều mức giá." }
            for (index in 0 until priceArray.length()) {
                val item = priceArray.optJSONObject(index)
                    ?: throw IOException("Tệp đồng bộ có mức giá không hợp lệ.")
                val product = item.optString("product").trim()
                val unit = item.optString("unit").trim()
                val price = item.optLong("sellPrice", -1L)
                require(product.isNotBlank() && unit.isNotBlank() && price >= 0L) {
                    "Tệp đồng bộ có mức giá thiếu thông tin hoặc không hợp lệ."
                }
                prices += SyncedSellPrice(product, unit, price)
            }
        }
        val orders = mutableListOf<SyncedSalesOrder>()
        manifest.optJSONArray("orders")?.let { ordersArray ->
            require(ordersArray.length() <= MAX_MOVEMENTS) { "Tệp đồng bộ có quá nhiều đơn bán." }
            for (index in 0 until ordersArray.length()) {
                val item = ordersArray.optJSONObject(index)
                    ?: throw IOException("Đơn bán trong tệp không hợp lệ.")
                val id = item.optString("id").trim()
                val customer = item.optString("customer", "Khách lẻ")
                val createdAt = item.optLong("createdAt", 0L)
                val completedAt = if (item.isNull("completedAt")) null else item.optLong("completedAt", 0L)
                val status = item.optString("status")
                val total = item.optLong("totalAmount", -1L)
                val paid = item.optLong("paidAmount", -1L)
                val refundPending = item.optLong("refundPending", 0L)
                require(id.isNotBlank() && createdAt > 0L && status in setOf("UNPAID", "PARTIALLY_PAID", "COMPLETED", "CANCELLED") &&
                    total >= 0L && paid >= 0L && refundPending >= 0L
                ) { "Đơn bán trong tệp thiếu dữ liệu hợp lệ." }
                val linesJson = item.optJSONArray("lines") ?: JSONArray()
                require(linesJson.length() <= MAX_MOVEMENTS) { "Đơn bán có quá nhiều sản phẩm." }
                val lines = List(linesJson.length()) { lineIndex ->
                    val line = linesJson.optJSONObject(lineIndex)
                        ?: throw IOException("Dòng sản phẩm trong đơn không hợp lệ.")
                    val quantity = line.optDouble("quantity", Double.NaN)
                    val lineId = line.optString("id").trim()
                    val product = line.optString("product").trim()
                    val unit = line.optString("unit").trim()
                    val unitPrice = line.optLong("unitPrice", -1L)
                    val lineTotal = line.optLong("lineTotal", -1L)
                    val position = line.optInt("position", lineIndex)
                    require(lineId.isNotBlank() && product.isNotBlank() && unit.isNotBlank() &&
                        quantity.isFinite() && quantity > 0.0 && unitPrice >= 0L && lineTotal >= 0L
                    ) { "Dòng sản phẩm trong đơn không hợp lệ." }
                    SyncedSalesLine(
                        lineId, product, unit, quantity, unitPrice, lineTotal,
                        position, line.optBoolean("productDeleted", false)
                    )
                }
                val paymentsJson = item.optJSONArray("payments") ?: JSONArray()
                require(paymentsJson.length() <= MAX_MOVEMENTS) { "Đơn bán có quá nhiều lần thanh toán." }
                val payments = List(paymentsJson.length()) { paymentIndex ->
                    val payment = paymentsJson.optJSONObject(paymentIndex)
                        ?: throw IOException("Khoản thanh toán trong đơn không hợp lệ.")
                    val paymentId = payment.optString("id").trim()
                    val amount = payment.optLong("amount", -1L)
                    val at = payment.optLong("at", 0L)
                    val kind = payment.optString("kind")
                    require(paymentId.isNotBlank() && amount > 0L && at > 0L && kind in setOf("PAYMENT", "REFUND")) {
                        "Khoản thanh toán trong đơn không hợp lệ."
                    }
                    SyncedPayment(paymentId, amount, at, kind)
                }
                orders += SyncedSalesOrder(
                    id, customer, createdAt, completedAt, status, total, paid,
                    refundPending, lines, payments
                )
            }
        }
        val windowDays = manifest.optInt("windowDays", DEFAULT_WINDOW_DAYS).coerceIn(1, 3650)
        return SyncFileData(parsed, prices, orders, windowDays)
    }
}
