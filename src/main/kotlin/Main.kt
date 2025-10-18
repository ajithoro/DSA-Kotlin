fun main() {
    val result = """
    """.trimIndent().split("\n").joinToString("\n") { it.removeDuplicateWhiteSpace() }
    println(result)
}

fun String.removeDuplicateWhiteSpace(): String {
    return this.replace("\\s+".toRegex(), " ")
}

fun createTableWith3Column(tableString: String): String {
    return (("| $tableString").replace("\t", " | ")
        .replace("\n", " |\n| ") + " |")
        .replaceFirst("\n", "\n|---|---|---|\n")
}

/*
fun main() {
    val string = """
    """.trimIndent()
    print(createTableWith3Column(tableString = string))
}

fun createTableWith3Column(tableString: String): String {
    return (("| $tableString").replace("\t", " | ")
        .replace("\n", " |\n| ") + " |")
        .replaceFirst("\n", "\n|---|---|---|\n")
}
*/
