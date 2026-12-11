package notes.design_patterns.book_head_first_java_codes.builder.house;

public class Window {
	String name;
	String material;
	
	public Window(String material) {
		this.name = "Window made out of " + material;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String toString() {
		return this.name;
	}
}

 
 
