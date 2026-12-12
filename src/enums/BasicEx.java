package enums;

public class BasicEx {
	
	enum Week{
		Monday, Tuesday, Wednesday, Thrusday, Friday, Saturday, Sunday
		/*these are enum constants
		Every single one of the constants are final, Static and public
		Since, its final, you can't create child enum
		type is week
		*/
	}
	
	public static void main(String[] args) {
		Week week;
		week = Week.Monday;
		
		for(Week days : Week.values()) {
			System.out.println(days);
		}
	}

}
