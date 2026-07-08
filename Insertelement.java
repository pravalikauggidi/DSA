package com.dsa.basic;

import java.util.Arrays;

public class Insertelement {

	public static void main(String[] args) {
		int arr[]= {1,0,3,0,2};
		int newArr[]= new int[arr.length];
		int j=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0) {
			 continue;
		}
			newArr[j]=arr[i];
			j++;
			
		}
		System.out.println(Arrays.toString(newArr));
}
}
