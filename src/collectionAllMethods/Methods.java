package collectionAllMethods;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Methods {

	
	public static void main(String[] args) {
		Collection<Integer> col = new ArrayList<Integer>();
		col.add(1);
		col.add(2);
		col.add(3);
		
		//Size Method
		
		System.out.println(col.size());
		
		//isEmpty Method, will tell if the collection is empty or not?
		
		System.out.println(col.isEmpty());
		
		//boolean contains (Object o) -> 1, 2, 3
		
		System.out.println(col.contains(3));
		
		//Object to Array -> Take your colection and store it into Array
		
		Object[] obj = col.toArray();
		
		System.out.println(obj); //This will give hash  value
		for(Object o : obj)
			System.out.println(o);
		
		//boolean add(E e) -> Add an element 
		
		boolean b = col.add(4);
		System.out.println(b);
		System.out.println(col);
		
		//boolean remove (Object obj) -> Remove the element
		
		System.out.println(col.remove(3));
		System.out.println(col);
		
		//addAll() -> boolean data type
		col.addAll(List.of(5,6,7,8,9,10));
		System.out.println(col);
		
		//containsAll -> boolean  
		System.out.println(col.containsAll(List.of(2,4,5,6,7)));
		
		//RemoveAll -> boolean data type
		
		//System.out.println(col.removeAll(col));
		System.out.println(col);
		
		//retainAll -> Intersection -> Whatever entered will be retained rest will be removed, provided entered value are avaialble in the list, take below example
		
		System.out.println(col.retainAll(List.of(2,3,6,7,8,10,12)));
		System.out.println(col);
		
		//clear method -> clear all the value in col
		col.clear();
		System.out.println(col);
	}
}
