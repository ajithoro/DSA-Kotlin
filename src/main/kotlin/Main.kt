package org.horo

fun main() {
    val result = """
    """.trimIndent().split("\n").joinToString("\n") { it.removeDuplicateWhiteSpace() }
    println(result)
}

fun String.removeDuplicateWhiteSpace(): String {
    return this.replace("\\s+".toRegex(), " ")
}
