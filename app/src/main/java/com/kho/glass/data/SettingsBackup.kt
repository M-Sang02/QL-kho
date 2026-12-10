package com.kho.glass.data

import android.content.Context
import android.net.Uri
import android.util.Base64
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.IOException
import java.util.UUID

data class SettingsQrAccount(
    val id: String,
    val recipientName: String,
    val accountNumber: String,
    val bankName: String,
    val note: String,
    val imagePath: String?
)

data class SettingsBackupData(
    val warehouseName: String,
    val settings: Map<String, String>,
    val qrAccounts: List<SettingsQrAccount>,
    val fileType: String = SettingsBackup.FILE_TYPE_SETTINGS
)

object SettingsBackup {
    const val FILE_TYPE_SETTINGS = "qlkho_settings"
    const val FILE_TYPE_WAREHOUSE = "ql_kho"
    private const val FORMAT_VERSION = 1
    private const val MAX_BYTES = 25 * 1024 * 1024

    fun deleteImportedImages(data: SettingsBackupData) {
        data.qrAccounts.mapNotNull { it.imagePath }.forEach { File(it).delete() }
    }

    fun write(
        context: Context,
        destination: Uri,
        warehouseName: String,
        settings: Map<String, String>,
        qrAccounts: List<SettingsQrAccount>,
        fileType: String = FILE_TYPE_SETTINGS
    ) {
        val rows = JSONArray()
        qrAccounts.forEach { account ->
            val image = account.imagePath?.let { path -> File(path).takeIf { it.isFile } }
            rows.put(
                JSONObject()
                    .put("id", account.id)
                    .put("recipientName", account.recipientName)
                    .put("accountNumber", account.accountNumber)
                    .put("bankName", account.bankName)
                    .put("note", account.note)
                    .put("image", image?.let { Base64.encodeToString(it.readBytes(), Base64.NO_WRAP) } ?: JSONObject.NULL)
            )
        }
        val values = JSONObject().apply { settings.forEach { (key, value) -> put(key, value) } }
        val document = JSONObject()
            .put("formatVersion", FORMAT_VERSION)
            .put("fileType", fileType)
            .put("warehouseName", warehouseName)
            .put("settings", values)
            .put("qrAccounts", rows)
        val output = context.contentResolver.openOutputStream(destination, "w")
            ?: throw IOException("Không mở được tệp sao lưu cài đặt.")
        output.buffered().use { stream -> stream.write(document.toString().toByteArray(Charsets.UTF_8)) }
    }

    fun read(context: Context, source: Uri): SettingsBackupData {
        val input = context.contentResolver.openInputStream(source)
            ?: throw IOException("Không mở được tệp sao lưu cài đặt.")
        val buffer = ByteArrayOutputStream()
        input.buffered().use { stream ->
            val chunk = ByteArray(DEFAULT_BUFFER_SIZE)
            while (true) {
                val size = stream.read(chunk)
                if (size < 0) break
                if (buffer.size() + size > MAX_BYTES) throw IOException("Tệp cài đặt vượt giới hạn dung lượng.")
                buffer.write(chunk, 0, size)
            }
        }
        val json = try {
            JSONObject(String(buffer.toByteArray(), Charsets.UTF_8))
        } catch (failure: JSONException) {
            throw IOException("Tệp cài đặt không đúng định dạng.", failure)
        }
        require(json.optInt("formatVersion") == FORMAT_VERSION) { "Phiên bản tệp cài đặt không được hỗ trợ." }
        val fileType = json.optString("fileType", FILE_TYPE_SETTINGS)
        require(fileType in setOf(FILE_TYPE_SETTINGS, FILE_TYPE_WAREHOUSE)) {
            "Loại tệp cài đặt/kho không được hỗ trợ."
        }
        val settingsJson = json.optJSONObject("settings") ?: JSONObject()
        val settings = settingsJson.keys().asSequence().associateWith { settingsJson.optString(it) }
        val imageDirectory = File(context.filesDir, "qr-images")
        if (!imageDirectory.exists() && !imageDirectory.mkdirs()) throw IOException("Không tạo được thư mục ảnh QR.")
        val createdFiles = mutableListOf<File>()
        try {
            val array = json.optJSONArray("qrAccounts") ?: JSONArray()
            val accounts = List(array.length()) { index ->
                val row = array.optJSONObject(index) ?: throw IOException("Thông tin QR trong tệp không hợp lệ.")
                val imagePath = if (row.isNull("image")) null else {
                    val bytes = try { Base64.decode(row.getString("image"), Base64.DEFAULT) }
                    catch (failure: IllegalArgumentException) { throw IOException("Ảnh QR trong tệp không hợp lệ.", failure) }
                    val imageFile = File(imageDirectory, "settings_${UUID.randomUUID()}.jpg")
                    imageFile.writeBytes(bytes)
                    createdFiles += imageFile
                    imageFile.absolutePath
                }
                SettingsQrAccount(
                    id = row.optString("id").ifBlank { UUID.randomUUID().toString() },
                    recipientName = row.optString("recipientName"),
                    accountNumber = row.optString("accountNumber"),
                    bankName = row.optString("bankName"),
                    note = row.optString("note", "Nhấn giữ để sao chép"),
                    imagePath = imagePath
                )
            }
            return SettingsBackupData(
                warehouseName = json.optString("warehouseName", "Kho của tôi"),
                settings = settings,
                qrAccounts = accounts,
                fileType = fileType
            )
        } catch (failure: Exception) {
            createdFiles.forEach { it.delete() }
            throw failure
        }
    }
}
