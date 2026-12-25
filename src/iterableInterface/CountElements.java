package iterableInterface;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

//Create an ArrayList containing 7 integers. Use an Iterator to count how many elements are present in the list.

public class CountElements {
	public static void main(String[] args) {
			
		ArrayList<Integer> list = new ArrayList<>(List.of(12,34,5,13,45,67,86));
		
		Iterator it = list.iterator();
		
		int totalCount = 0;
		
		while(it.hasNext()) {
			
			it.next();
			totalCount++;
		}
		
		System.out.println(totalCount);
	}
}
