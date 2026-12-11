package notes.design_patterns.book_head_first_java_codes.decorator.starbuzzWithSizes;

public class Espresso extends Beverage {
  
	public Espresso() {
		description = "Espresso";
	}
  
	public double cost() {
		return 1.99;
	}
}

