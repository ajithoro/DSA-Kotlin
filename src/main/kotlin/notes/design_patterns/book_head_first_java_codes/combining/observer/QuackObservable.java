package notes.design_patterns.book_head_first_java_codes.combining.observer;

public interface QuackObservable {
	public void registerObserver(Observer observer);
	public void notifyObservers();
}
