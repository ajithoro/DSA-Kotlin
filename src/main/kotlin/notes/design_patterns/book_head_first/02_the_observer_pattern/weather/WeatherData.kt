package notes.design_patterns.book_head_first.`02_the_observer_pattern`.weather

class WeatherData(val observers: MutableList<Observer>
) : Subject {
    private var pressure: Float = 0F
    private var humidity: Float = 0F
    private var temp: Float = 0F

    override fun registerObserver(observer: Observer) {
        observers.add(observer)
    }

    override fun removeObserver(observer: Observer) {
        observers.remove(observer)
    }

    override fun notifyObservers() {
        for (observer in observers) {
            observer.update(
                temp = temp,
                humidity = humidity,
                pressure = pressure
            )
        }
    }

    fun measurementChanged() {
        notifyObservers()
    }

    fun setMeasurements(temp: Float, humidity: Float, pressure: Float) {
        this.temp = temp
        this.humidity = humidity
        this.pressure = pressure
        measurementChanged()
    }

    fun getTemperature(): Float {
        return temp
    }

    fun getHumidity(): Float {
        return humidity
    }

    fun getPressure(): Float {
        return pressure
    }
}
