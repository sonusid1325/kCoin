package kcoin

import kcoin.crypto.sha256

fun main(args: Array<String>) {
    val x = "Hello World!!!"
    println(x.sha256())
}