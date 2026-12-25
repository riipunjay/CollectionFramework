package iterableInterface;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
 * Create an ArrayList containing:
10, 20, 30, 40, 50
Use an Iterator to calculate and print the sum of all elements.*/
public class SumOfElements {

	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<Integer>(List.of(10,20,30,40,50));
		Iterator<Integer> it = list.iterator();
		
		int sum = 0;
		while(it.hasNext()) {
			sum = sum + it.next(); 
		}
		
		System.out.println(sum);
	}
}
