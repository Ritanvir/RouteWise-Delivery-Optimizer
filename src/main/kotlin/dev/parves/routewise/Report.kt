package dev.parves.routewise

object ReportRenderer {
    fun render(plan: RoutePlan): String = buildString {
        appendLine("RouteWise plan")
        appendLine("Vehicle capacity: ${plan.capacity}")
        appendLine("Total parcel demand: ${plan.totalDemand} (${if (plan.isCapacityValid) "OK" else "OVER CAPACITY"})")
        appendLine("Stops: ${plan.orderedStops.joinToString(" -> ") { it.id }}")
        appendLine("Distance: ${"%.1f".format(plan.totalDistanceKm)} km")
        appendLine("Late stops: ${plan.lateStopCount}")
        appendLine()
        appendLine("Detailed schedule:")
        plan.visits.forEach { visit ->
            val late = if (visit.lateByMinutes > 0) ", late by ${visit.lateByMinutes} min" else ""
            appendLine("- ${visit.stop.id} ${visit.stop.name}: ETA minute ${visit.arrivalMinute}$late")
        }
    }
}
