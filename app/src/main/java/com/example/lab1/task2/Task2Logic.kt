package com.example.lab1.task2

import java.util.Locale

fun computeTask2(
    Hg_s: String,
    Cg_s: String,
    Og_s: String,
    Sg_s: String,
    Qdaf_s: String,
    Wr_s: String,
    Ad_s: String,
    Vg_s: String
): String {
    try {
        val Hg = Hg_s.toDoubleOrNull() ?: 0.0
        val Cg = Cg_s.toDoubleOrNull() ?: 0.0
        val Og = Og_s.toDoubleOrNull() ?: 0.0
        val Sg = Sg_s.toDoubleOrNull() ?: 0.0
        val Qdaf = Qdaf_s.toDoubleOrNull() ?: 0.0
        val Wr = Wr_s.toDoubleOrNull() ?: 0.0
        val Ad = Ad_s.toDoubleOrNull() ?: 0.0
        val Vg = Vg_s.toDoubleOrNull() ?: 0.0

        if (Wr >= 100.0) return "Помилка: Wᵣ має бути < 100"

        // коефіцієнт перерахунку елементів (горюча → робоча)
        val factorCHOS = (100.0 - Wr - Ad) / 100.0

        val Cp = Cg * factorCHOS
        val Hp = Hg * factorCHOS
        val Op = Og * factorCHOS
        val Sp = Sg * factorCHOS

        // зола та ванадій на робочу масу
        val Ap = Ad * (100.0 - Wr) / 100.0
        val Vp = Vg * (100.0 - Wr) / 100.0

        // теплота згоряння на робочу масу
        val massFraction = (100.0 - Wr - Ap) / 100.0
        val Qr = Qdaf * massFraction

        fun f(x: Double, d: Int = 4) = String.format(Locale.US, "%.${d}f", x)

        return buildString {
            appendLine("Дано (горюча маса):")
            appendLine("Hᵍ=${f(Hg)}%  Cᵍ=${f(Cg)}%  Oᵍ=${f(Og)}%  Sᵍ=${f(Sg)}%")
            appendLine("Qdaf=${f(Qdaf)} МДж/кг")
            appendLine()
            appendLine("Перерахунок на робочу масу:")
            appendLine("Hₚ=${f(Hp)}%  Cₚ=${f(Cp)}%  Oₚ=${f(Op)}%  Sₚ=${f(Sp)}%")
            appendLine("Aₚ=${f(Ap)}%  Vₚ=${f(Vp)} мг/кг")
            appendLine()
            appendLine("Нижча теплота згоряння (робоча маса):")
            appendLine("Qᵣ=${f(Qr)} МДж/кг")
        }
    } catch (e: Exception) {
        return "Помилка обчислення: ${e.localizedMessage}"
    }
}
