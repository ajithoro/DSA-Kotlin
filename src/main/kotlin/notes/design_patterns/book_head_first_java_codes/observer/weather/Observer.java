package notes.design_patterns.book_head_first_java_codes.observer.weather;

public interface Observer {
	public void update(float temp, float humidity, float pressure);
}
