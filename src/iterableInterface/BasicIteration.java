package iterableInterface;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

//Create an ArrayList containing 5 integers. Use an Iterator to print all elements.
public class BasicIteration {

	public static void main(String[] args) {
		ArrayList list = new ArrayList<>(List.of(12,12,45,64,134));
		
		Iterator it = list.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
	}
}
