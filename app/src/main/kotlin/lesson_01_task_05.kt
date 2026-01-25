package org.example.app

fun main() {
    val allSeconds: Short = 6480
    var hours: Int
    var minuts: Int
    var seconds: Int
    var ostatokM: Int
    hours = allSeconds / (3600)
    ostatokM = allSeconds - (hours * 3600)
    minuts = ostatokM / 60
    seconds = ostatokM - (minuts * 60)

    println("$hours:$minuts:$seconds")

}