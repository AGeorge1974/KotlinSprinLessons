package org.example.app.Lesson_02

fun main() {
    val crystal = 7
    val iron = 11
    val baff = 20

    var baffCrystal: Int
    var baffIron: Int

    baffCrystal = crystal / 100 * baff
    baffIron = iron / 100 * baff

    println("бонус кристаллической руды $baffCrystal")
    println("бонус железной  руды $baffIron")

}
