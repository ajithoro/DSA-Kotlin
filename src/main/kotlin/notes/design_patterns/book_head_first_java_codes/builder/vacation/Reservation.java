package notes.design_patterns.book_head_first_java_codes.builder.vacation;

import java.time.LocalDate;

public class Reservation {
	LocalDate arrivalDate;
	int nights;
	
	public void setArrivalDate(int year, int month, int day) {
		this.arrivalDate = LocalDate.of(year, month, day);
	}
	public LocalDate getArrivalDate() {
		return this.arrivalDate;
	}
	public void setNights(int nights) {
		this.nights = nights;
	}
	public int getNights() {
		return this.nights;
	}
}
