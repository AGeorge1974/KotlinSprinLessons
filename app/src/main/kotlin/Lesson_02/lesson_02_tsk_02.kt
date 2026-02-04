package org.example.app.Lesson_02

fun main() {
    val countOsnSotr = 50
    val salaryOsnSotr = 30000
    val countDopSotr = 30
    val salaryDopSotr = 20000

    var sumOsnSotr: Int
    var sumDopSotr: Int
    var sumAll: Int
    var sumAverage: Double

    sumOsnSotr = countOsnSotr * salaryOsnSotr
    sumDopSotr = countDopSotr * salaryDopSotr

    sumAll = sumOsnSotr+sumDopSotr

    sumAverage = ((sumAll) / (countOsnSotr + countDopSotr)).toDouble()
    println("ЗП основных сотрудников $sumOsnSotr")
    println("Общие затраты на ЗП $sumAll")
    println("Средняя ЗП $sumAverage")
}

