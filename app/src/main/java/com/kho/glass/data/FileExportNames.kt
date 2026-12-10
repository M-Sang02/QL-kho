package com.kho.glass.data

import java.text.Normalizer
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object FileExportNames {
    private fun stamp(now: Long = System.currentTimeMillis()): String =
        SimpleDateFormat("H'h'mm_dd-MM-yy", Locale("vi", "VN"))
            .format(Date(now))
            .lowercase(Locale.ROOT)

    fun inventory(now: Long = System.currentTimeMillis()) = "qlkho_s.luu_${stamp(now)}.zip"
    fun sync(now: Long = System.currentTimeMillis()) = "qlkho_d.bo_${stamp(now)}.json"
    fun settings(now: Long = System.currentTimeMillis()) = "qlkho_c.dat_${stamp(now)}.zip"

    fun warehouse(name: String): String {
        val slug = Normalizer.normalize(name.trim().lowercase(Locale.ROOT), Normalizer.Form.NFD)
            .replace("đ", "d")
            .replace(Regex("\\p{Mn}+"), "")
            .replace(Regex("[^a-z0-9]+"), "-")
            .trim('-')
            .take(80)
            .ifBlank { "kho" }
        return "ql_kho_$slug.json"
    }
}
