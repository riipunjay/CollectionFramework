package setAndMaps;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SetDemo {
	
	public static void main(String[] args) {
		
		Set<String> set = new HashSet<>();
		
		set.add("Ripunjay");
		set.add("Rohit");
		set.add("Sachin");
		set.add("Aditya");
		set.add("Rohan");
		
		System.out.println(set.contains("Bhatija"));
		System.out.println(set);
		
		
		System.out.println("Learning about MAP");
		Map<Integer, String> map = new HashMap<>();
		map.put(17, "Ripunjay");
		map.put(16, "Sachin");
		map.put(21, "Rohit");
		map.put(4, "Shivam");
		map.put(5, "Blr");
		//Till 1 to 16 it would follow the same pattern With a default HashMap capacity of 16, 
		System.out.println(map.containsKey(6));
		System.out.println(map.containsValue("Ripunjay"));
		System.out.println(map);
		System.out.println(map.get(4));
		
	}

}
