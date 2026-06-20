package dev.parves.routewise

import kotlin.math.hypot

data class Stop(
    val id: String,
    val name: String,
    val x: Double,
    val y: Double,
    val demand: Int,
    val serviceMinutes: Int,
    val dueMinute: Int
) {
    fun distanceTo(other: Stop): Double = hypot(x - other.x, y - other.y)
}

data class Visit(
    val stop: Stop,
    val arrivalMinute: Int,
    val lateByMinutes: Int
)

data class RoutePlan(
    val orderedStops: List<Stop>,
    val visits: List<Visit>,
    val totalDistanceKm: Double,
    val totalDemand: Int,
    val capacity: Int
) {
    val isCapacityValid: Boolean get() = totalDemand <= capacity
    val lateStopCount: Int get() = visits.count { it.lateByMinutes > 0 }
}
