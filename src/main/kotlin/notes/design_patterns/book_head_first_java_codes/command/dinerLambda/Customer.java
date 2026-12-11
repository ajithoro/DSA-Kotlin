package notes.design_patterns.book_head_first_java_codes.command.dinerLambda;

public class Customer {
	Waitress waitress;
	Cook cook;
	Order o;
	public Customer(Waitress waitress, Cook cook) {
		this.waitress = waitress;
		this.cook = cook;
	}
	public void createOrder() {
		Order o = () -> { cook.makeBurger(); cook.makeFries(); };
	}
	public void hungry() {
		waitress.takeOrder(o);
	}
}
