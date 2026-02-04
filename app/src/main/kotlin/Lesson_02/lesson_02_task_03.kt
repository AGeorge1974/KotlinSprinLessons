package org.example.app.Lesson_02

fun main() {
    val hours1 = 9
    val minuts1 = 39
    val timePath = 457
    var hours2 : Int
    var minuts2 : Int
    var timeEnd: Int

    timeEnd = hours1 * 60 + minuts1 + timePath
    hours2 = timeEnd / 60
    minuts2 = timeEnd - (hours2 * 60)

    print("Время прибытия: ")
    print("%02d".format(hours2))
    print(":")
    print("%02d".format(minuts2))
}

