package iterableInterface;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

public class DifferentInterfaceIterator {
	
	public static void main(String[] args) {
		Collection c = new ArrayList();
		c.add(12);
		c.add(20);
		c.add(200);
		c.add(123);
		c.add(40);
		
		Collection c1 = new HashSet();
		c1.add(12);
		c1.add(20);
		c1.add(200);
		c1.add(123);
		c1.add(40);
		
		Iterator it = c.iterator();
		System.out.println("Printing with Object as Array List");
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		System.out.println("printing with object as HashSet");
		Iterator it2 = c1.iterator();
		while(it2.hasNext()) {
			System.out.println(it2.next());
		}
		
	}

}
