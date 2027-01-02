package listCollection;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ArrayListMethods {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();

		
		// Adding some value in list
		list.add(31);
		list.add(12);
		list.add(88);

//		System.out.println(list);

		// Getting a value form Index OUTPUT -> 81
//		System.out.println(list.get(2));

		// How to insert some value in list
		list.set(2, 44);
//		System.out.println(list);

		// Add all method, helps add the set of value at specific index.
		list.addAll(0, List.of(6, 5, 8, 12));
//		System.out.println(list);

		// Remove
//		list.remove(0);
		System.out.println(list);

//		System.out.println(list.indexOf(31)); //It will return 3, but if you givea value which is not available in the list, it will return -1
//		System.out.println(list.lastIndexOf(6)); //lastIndexOf() does not mean it returns the last index of the entire list. 
		// It returns the index of the last occurrence of the particular element you
		// provide.

		ListIterator<Integer> it = list.listIterator(7); //for using Previous pass the index in here!!!
//		//Use of has Next and next to iterate all the values
//		while(it.hasNext()) {
//			System.out.println(it.next());
//		}

		while (it.hasPrevious()) {
			System.out.println(it.previous()); // This is reverse the lsit
		}

//		while(it.hasPrevious()) {
//			System.out.println(it.previousIndex()); //This will give the index reverse
//			it.previous();
//		}
		
		List<Integer> l = List.of(1,2,3,4,5,6,7,8,9);
		System.out.println(l);
		//l.add(10); //UnsupportedOperationException

		List<Integer> l2 = List.copyOf(l);
		System.out.println(l2);
//		l2.add(10);//This will result in the same Unsupported Operation Exception Error
		
	}

}
