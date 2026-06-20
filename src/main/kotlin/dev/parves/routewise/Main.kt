package dev.parves.routewise

import java.nio.file.Path
import kotlin.io.path.exists

fun main(args: Array<String>) {
    if (args.isEmpty()) {
        println("Usage: gradle run --args=\"sample/stops.csv [--capacity=25]\"")
        return
    }
    val input = Path.of(args.first())
    if (!input.exists()) error("Input file not found: $input")
    val capacity = args.option("--capacity")?.toIntOrNull() ?: 25
    val stops = CsvStops.read(input)
    val plan = RouteOptimizer().optimize(stops, capacity)
    println(ReportRenderer.render(plan))
}

private fun Array<String>.option(name: String): String? = firstOrNull { it.startsWith("$name=") }
    ?.substringAfter("=")
