package com.mapup_assessment.mygpstracker.ui.screens

import com.mapup_assessment.mygpstracker.data.entity.LocationEntity

object DistanceUtil {

    fun calculateDistance(locations: List<LocationEntity>): Float {
        var total = 0f
        for (i in 1 until locations.size) {
            val prev = locations[i - 1]
            val curr = locations[i]

            val results = FloatArray(1)
            android.location.Location.distanceBetween(
                prev.latitude, prev.longitude,
                curr.latitude, curr.longitude,
                results
            )
            total += results[0]
        }
        return total // meters
    }
}
