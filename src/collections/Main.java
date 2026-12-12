package collections;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class Main {

	public static void main(String[] args) {
		
		List<Integer> list = new LinkedList();
		list.add(23);
		list.add(32);
		list.add(93);
		list.add(77);
		list.add(12);
		
		System.out.println(list);
		
		List<Integer> list2 = new Vector();
		list2.add(12);
		list2.add(98);
		System.out.println(list2);
	}
}
