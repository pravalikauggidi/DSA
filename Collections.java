package com.dsa.basic;

import java.util.HashMap;
import java.util.Map;

public class Collections {

	public static void main(String[] args) {
		int arr[]={1,3,7,4,5};
		int target = 9;
		Map<Integer,Integer> map = new HashMap<>();
		for(int i=0;i<arr.length;i++) {
			int complemnt =target-arr[i];
			if(map.containsKey(complemnt)) {
				System.out.println("index:"+map.get(complemnt)+" "+i);
				return;
			}
			map.put(arr[i], i);
		}
		 

	}

}
