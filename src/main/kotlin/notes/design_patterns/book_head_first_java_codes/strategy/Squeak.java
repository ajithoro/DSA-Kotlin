package notes.design_patterns.book_head_first_java_codes.strategy;

public class Squeak implements QuackBehavior {
	public void quack() {
		System.out.println("Squeak");
	}
}
