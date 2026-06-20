package dev.parves.routewise

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class RouteWiseTest {
    @Test
    fun `distance uses euclidean geometry`() {
        val a = Stop("A", "A", 0.0, 0.0, 0, 0, 100)
        val b = Stop("B", "B", 3.0, 4.0, 0, 0, 100)
        assertEquals(5.0, a.distanceTo(b))
    }

    @Test
    fun `optimizer returns depot at both ends`() {
        val plan = RouteOptimizer().optimize(sampleStops(), capacity = 20)
        assertEquals("DEPOT", plan.orderedStops.first().id)
        assertEquals("DEPOT", plan.orderedStops.last().id)
        assertTrue(plan.totalDistanceKm > 0.0)
    }

    @Test
    fun `capacity validity flags overloaded route`() {
        val plan = RouteOptimizer().optimize(sampleStops(), capacity = 5)
        assertTrue(!plan.isCapacityValid)
    }

    private fun sampleStops() = listOf(
        Stop("DEPOT", "Warehouse", 0.0, 0.0, 0, 0, 999),
        Stop("S1", "A", 2.0, 4.0, 4, 8, 70),
        Stop("S2", "B", 5.0, 3.0, 3, 6, 65),
        Stop("S3", "C", 1.0, 2.0, 5, 10, 50)
    )
}
