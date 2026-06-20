package dev.parves.routewise

import java.nio.file.Files
import java.nio.file.Path

object CsvStops {
    fun read(path: Path): List<Stop> {
        val lines = Files.readAllLines(path).filter { it.isNotBlank() }
        require(lines.firstOrNull() == "id,name,x,y,demand,serviceMinutes,dueMinute") {
            "CSV header must be: id,name,x,y,demand,serviceMinutes,dueMinute"
        }
        return lines.drop(1).map { line ->
            val parts = line.split(',').map { it.trim() }
            require(parts.size == 7) { "Invalid CSV row: $line" }
            Stop(
                id = parts[0],
                name = parts[1],
                x = parts[2].toDouble(),
                y = parts[3].toDouble(),
                demand = parts[4].toInt(),
                serviceMinutes = parts[5].toInt(),
                dueMinute = parts[6].toInt()
            )
        }
    }
}
