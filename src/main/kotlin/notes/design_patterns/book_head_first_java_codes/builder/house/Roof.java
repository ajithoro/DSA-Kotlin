package notes.design_patterns.book_head_first_java_codes.builder.house;

public class Roof {
	String name;
	String material;
	
	public Roof(String material) {
		this.name = "Roof made out of " + material;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String toString() {
		return this.name;
	}
}

 
 
