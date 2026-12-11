package notes.design_patterns.book_head_first.`02_the_observer_pattern`.weather


fun main() {
    val weatherData = WeatherData(mutableListOf())

    val currentConditionDisplay = CurrentConditionDisplay(weatherData)
    val statisticsDisplay = StatisticsDisplay(weatherData)
    val forecastDisplay = ForecastDisplay(weatherData)

    weatherData.setMeasurements(80f, 65f, 30.4f)
    weatherData.setMeasurements(82f, 70f, 29.2f)
    weatherData.setMeasurements(78f, 90f, 29.2f)

    weatherData.removeObserver(forecastDisplay)
    weatherData.setMeasurements(62f, 90f, 28.1f)
}
