package notes.design_patterns.book_head_first.`02_the_observer_pattern`.weather

import kotlin.math.max
import kotlin.math.min

class StatisticsDisplay(private val weatherData: Subject): Observer, DisplayElement {

    private var minTemp: Float = Float.MAX_VALUE
    private var maxTemp: Float = 0F
    private var numReadings: Float = 0F
    private var tempSum: Float = 0F

    init {
        weatherData.registerObserver(this)
    }

    override fun update(temp: Float, humidity: Float, pressure: Float) {
        tempSum += temp
        numReadings++
        maxTemp = max(temp, maxTemp)
        minTemp = min(temp, minTemp)
        display()
    }

    override fun display() {
        println("AVg/Max/Min temperature: ${tempSum/numReadings}/$maxTemp/${minTemp}")
    }
}
