package iterableInterface;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

//Create an ArrayList containing 5 names. Use an Iterator to check whether the list contains "Rahul" and print all names.

public class CheckElements {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>(List.of("Ripunjay", "Rahul", "Sachin", "Saurabh", "Shivam"));
		
		Iterator<String> it = list.iterator();
		
		//If we have to iterate all the values inthe list, we can simply use the For each loop. 
//		for(String name : list) {
//			System.out.println(name);
//		}
		while(it.hasNext()) {
			
			String name = it.next();
			
			if(name.equalsIgnoreCase("RahuL"))
				System.out.println("Rahul exists in the list");
			
		System.out.println(name);
		}
		
	}
}
