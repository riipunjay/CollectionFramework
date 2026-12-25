package iterableInterface;
/*
 * Create an ArrayList containing: 11, 22, 33, 44, 55, 66 Use an Iterator to print only even numbers.*/

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PrintOnlyEvenNumbers {

	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<>(List.of(11,22,33,44,55,66));
		Iterator<Integer> it = list.iterator();
		
		while(it.hasNext()) {
			int store = it.next();
			
			if(store % 2 == 0) {
				System.out.println(store);
			}
		}
	}
}
