package enums;

public class BasicEx {

	enum Week implements A{
		Monday, Tuesday, Wednesday, Thrusday, Friday, Saturday, Sunday;
		/*
		 * these are enum constants Every single one of the constants are final, Static
		 * and public Since, its final, you can't create child enum type is week
		 */
		
		//Creation of constructor
		Week(){
			System.out.println("Constructor called for " + this);
		}

		@Override
		public void hello() {
			System.out.println("Hello, Enum implemented the Interface A");
		}
	}
	
	

	public static void main(String[] args) {
		Week week;
		week = Week.Monday;
		System.out.println(week);

		for (Week days : Week.values()) {
			System.out.println(days + " Position: " + days.ordinal());
		}

		System.out.println(week.ordinal()); // Ordinal -> means position of the enum declaration
		week.hello(); //overriden method is printed
	}

}
