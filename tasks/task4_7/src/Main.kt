fun main(args: Array<String>) {
    if (args.size != 1) {
        println("Please provide a filename.")
        return
    }

    var longestLine = 0
    var longestLength = 0
    var lineNumber = 0

    java.io.File(args[0]).forEachLine { line ->
        lineNumber++

        if (line.length > longestLength) {
            longestLength = line.length
            longestLine = lineNumber
        }
    }

    if (longestLine == 0) {
        println("The file is empty.")
    } else {
        println("Line $longestLine is the longest (length = $longestLength)")
    }
}
