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
    val prices: List<SyncedSellPrice> = emptyList()
)

data class SyncedSellPrice(
    val productName: String,
    val unitName: String,
    val sellPrice: Long
)

data class SyncFileData(
    val movements: List<SyncedMovement>,
    val prices: List<SyncedSellPrice>
)

object MovementSync {
    const val MIME_TYPE = "application/json"
    const val MOVEMENT_PREFIX = "SYNC_"
    const val WINDOW_DAYS = 30
    val WINDOW_MILLIS: Long = WINDOW_DAYS * 24L * 60L * 60L * 1000L

    // Only plain stock-delta movements sync; archive/delete bookkeeping is
    // device-local and would leave stock and archived stock out of step.
    // OPENING travels too, but is applied only for units created during the
    // import (a unit that already exists locally has its own baseline).
    val SYNCABLE_TYPES = setOf("OPENING", "RECEIVE", "SALE", "CANCEL_SALE", "RESTORE")

    private const val MANIFEST_VERSION = 1
    private const val MAX_MOVEMENTS = 20_000
    private const val MAX_FILE_BYTES = 8 * 1024 * 1024

    fun write(
        context: Context,
        destination: Uri,
        movements: List<SyncedMovement>,
        prices: List<SyncedSellPrice> = emptyList()
    ) {
        val manifest = JSONObject()
            .put("formatVersion", MANIFEST_VERSION)
            .put("windowDays", WINDOW_DAYS)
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
        return SyncFileData(parsed, prices)
    }
}
