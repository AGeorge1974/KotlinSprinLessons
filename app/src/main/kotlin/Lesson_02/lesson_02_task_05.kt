package org.example.app.Lesson_02

import kotlin.math.pow

fun main() {
    val p = 70_000.00
    val t = 20
    val r = 16.7f
    val n = 1
    var summa: Double

    summa = p * (1 + (r/100)/n).pow(n*t)

    print("сумма = ")
    println("%.3f.".format(summa))

}
