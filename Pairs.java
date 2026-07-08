package com.dsa.basic;

import java.util.HashMap;
import java.util.Map;

public class Pairs {

	public static void main(String[] args) {
		int arr[]= {1,5,7,4,2};
	    int differences=2;
	    Map<Integer ,Integer> map = new HashMap<>();
	    for(int i=0;i<arr.length;i++) {
	    	int nums = arr[i];
	    	if(map.containsKey(differences-nums)) {
	    		System.out.println("pair found");
	    		System.out.println("index:"+map.get(differences-nums)+" "+i);
	    		System.out.println("values:"+(differences-nums)+" "+nums);
	    		return;
	    	}
	    	if(map.containsKey(differences+nums)) {
	    		System.out.println("pair found");
	    		System.out.println("index:"+map.get(differences+nums)+" "+i);
	    		System.out.println("values:"+(differences+nums)+" "+nums);
	    		return;
	    	}
	    	map.put(arr[i], nums);
	    }
	    System.out.println("no pair found");
	}

}
