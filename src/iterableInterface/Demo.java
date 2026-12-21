package iterableInterface;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Demo {

	public static void main(String[] args) {
		List list = new ArrayList();
		list.add(12);
		list.add(23);
		list.add(35);
		list.add(47);
		list.add(88);
		
		Iterator<Integer> it= list.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
	}
}
