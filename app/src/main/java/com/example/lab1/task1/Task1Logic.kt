package com.example.lab1.task1

import java.util.Locale

fun computeTask1(
    Hp_s: String,
    Cp_s: String,
    Sp_s: String,
    Np_s: String,
    Op_s: String,
    Wp_s: String,
    Ap_s: String
): String {
    try {
        val H = Hp_s.toDoubleOrNull() ?: 0.0
        val C = Cp_s.toDoubleOrNull() ?: 0.0
        val S = Sp_s.toDoubleOrNull() ?: 0.0
        val N = Np_s.toDoubleOrNull() ?: 0.0
        val O = Op_s.toDoubleOrNull() ?: 0.0
        val W = Wp_s.toDoubleOrNull() ?: 0.0
        val A = Ap_s.toDoubleOrNull() ?: 0.0

        if (W >= 100.0) return "Помилка: Wₚ має бути < 100"
        if (W + A >= 100.0) return "Помилка: Wₚ + Aₚ має бути < 100"

        val krs = 100.0 / (100.0 - W)
        val krg = 100.0 / (100.0 - W - A)

        val Hc = H * krs
        val Cc = C * krs
        val Sc = S * krs
        val Nc = N * krs
        val Oc = O * krs
        val Ac = A * krs
        val sumDry = Hc + Cc + Sc + Nc + Oc + Ac

        val Hg = H * krg
        val Cg = C * krg
        val Sg = S * krg
        val Ng = N * krg
        val Og = O * krg
        val sumComb = Hg + Cg + Sg + Ng + Og

        val Qr_kJ = 339 * C + 1030 * H - 108.8 * (O - S) - 25 * W
        val Qr_MJ = Qr_kJ / 1000
        val Qd_kJ = 339 * Cc + 1030 * Hc - 108.8 * (Oc - Sc)
        val Qd_MJ = Qd_kJ / 1000
        val Qdaf_kJ = 339 * Cg + 1030 * Hg - 108.8 * (Og - Sg)
        val Qdaf_MJ = Qdaf_kJ / 1000

        fun f(x: Double, d: Int = 4) = String.format(Locale.US, "%.${d}f", x)

        return buildString {
            appendLine("KРС (робоча→суха): ${f(krs)}")
            appendLine("KРГ (робоча→горюча): ${f(krg)}")
            appendLine()
            appendLine("Склад сухої маси (%, сума = ${f(sumDry)}):")
            appendLine("Hₛ=${f(Hc)}  Cₛ=${f(Cc)}  Sₛ=${f(Sc)}  Nₛ=${f(Nc)}  Oₛ=${f(Oc)}  Aₛ=${f(Ac)}")
            appendLine()
            appendLine("Склад горючої маси (%, сума = ${f(sumComb)}):")
            appendLine("Hᵍ=${f(Hg)}  Cᵍ=${f(Cg)}  Sᵍ=${f(Sg)}  Nᵍ=${f(Ng)}  Oᵍ=${f(Og)}")
            appendLine()
            appendLine("Нижча теплота згоряння:")
            appendLine("Qₚ=${f(Qr_MJ)} МДж/кг (${f(Qr_kJ)} кДж/кг)")
            appendLine("Qd=${f(Qd_MJ)} МДж/кг (${f(Qd_kJ)} кДж/кг)")
            appendLine("Qdaf=${f(Qdaf_MJ)} МДж/кг (${f(Qdaf_kJ)} кДж/кг)")
        }
    } catch (e: Exception) {
        return "Помилка: ${e.localizedMessage}"
    }
}
