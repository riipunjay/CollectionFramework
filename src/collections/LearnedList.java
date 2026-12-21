package collections;

import java.util.ArrayList;
import java.util.List;

public class LearnedList {
	
	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<>();
		list.add(230);
		list.add(128);
		list.add(193);
		list.add(1234);
		System.out.println(list.size());
		System.out.println(list.isEmpty());
		System.out.println(list.contains(123));
		list.add(1235);
		list.remove(Integer.valueOf(1235));
		System.out.println(list);
		
		List<Integer> list2 = new ArrayList<>();
		list2.add(1234);
		list2.add(2934);
		list2.add(230);
		
		
//		list.addAll(list2);
//		System.out.println(list);
//		list.removeAll(list2); //Matching element from list will be removed, sincw 230 is available in both list and list2, 230 will be removed and only 230 will be visible
//		System.out.println(list);
//		System.out.println("==========");
		list.retainAll(list2);//Will retain all the values present in list2 as well as list. and remove all another values.
		System.out.println(list); 
	}

}
