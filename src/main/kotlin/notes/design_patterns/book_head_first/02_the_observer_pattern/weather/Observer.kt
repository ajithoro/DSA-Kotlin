package notes.design_patterns.book_head_first.`02_the_observer_pattern`.weather

interface Observer {
    fun update(temp: Float, humidity: Float, pressure: Float)

}
