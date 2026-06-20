package dev.parves.routewise

import kotlin.math.roundToInt

class RouteOptimizer(
    private val averageSpeedKmPerHour: Double = 35.0
) {
    fun optimize(stops: List<Stop>, capacity: Int): RoutePlan {
        require(stops.any { it.id == "DEPOT" }) { "One stop must have id DEPOT" }
        val depot = stops.first { it.id == "DEPOT" }
        val deliveries = stops.filterNot { it.id == "DEPOT" }
        val initial = nearestNeighbor(depot, deliveries)
        val improved = twoOpt(initial)
        return plan(depot, improved, capacity)
    }

    private fun nearestNeighbor(depot: Stop, deliveries: List<Stop>): List<Stop> {
        val unvisited = deliveries.toMutableList()
        val route = mutableListOf<Stop>()
        var current = depot
        while (unvisited.isNotEmpty()) {
            val next = unvisited.minWith(compareBy<Stop> { current.distanceTo(it) }.thenBy { it.dueMinute })
            route += next
            unvisited -= next
            current = next
        }
        return route
    }

    private fun twoOpt(route: List<Stop>): List<Stop> {
        if (route.size < 4) return route
        var best = route
        var improved = true
        while (improved) {
            improved = false
            for (i in 0 until best.size - 2) {
                for (k in i + 2 until best.size) {
                    val candidate = best.take(i) + best.subList(i, k + 1).reversed() + best.drop(k + 1)
                    if (routeDistance(candidate) < routeDistance(best)) {
                        best = candidate
                        improved = true
                    }
                }
            }
        }
        return best
    }

    private fun plan(depot: Stop, route: List<Stop>, capacity: Int): RoutePlan {
        var current = depot
        var minute = 0
        val visits = mutableListOf<Visit>()
        for (stop in route) {
            minute += travelMinutes(current, stop)
            val lateBy = (minute - stop.dueMinute).coerceAtLeast(0)
            visits += Visit(stop, arrivalMinute = minute, lateByMinutes = lateBy)
            minute += stop.serviceMinutes
            current = stop
        }
        val fullRoute = listOf(depot) + route + depot
        return RoutePlan(
            orderedStops = fullRoute,
            visits = visits,
            totalDistanceKm = routeDistance(route, depot),
            totalDemand = route.sumOf { it.demand },
            capacity = capacity
        )
    }

    private fun travelMinutes(a: Stop, b: Stop): Int = ((a.distanceTo(b) / averageSpeedKmPerHour) * 60).roundToInt().coerceAtLeast(1)

    private fun routeDistance(route: List<Stop>, depot: Stop? = null): Double {
        if (route.isEmpty()) return 0.0
        val stops = if (depot == null) route else listOf(depot) + route + depot
        return stops.zipWithNext().sumOf { (a, b) -> a.distanceTo(b) }
    }
}
