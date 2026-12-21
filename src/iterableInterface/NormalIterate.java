package iterableInterface;

import java.util.ArrayList;
import java.util.List;

public class NormalIterate {
	
	public static void main(String[] args) {
		List<Integer> list = new ArrayList();
		list.add(12);
		list.add(34);
		list.add(93);
		
		for(int i = 0; i<list.size(); i++) {
			System.out.println(list.get(i));
		}
		System.out.println("------------------");
		int arr[] = {12,34,56};
		for(int i = 0; i<arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

}
