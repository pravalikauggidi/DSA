package com.dsa.basic;

import java.util.Arrays;

public class DeleteElement {

	public static void main(String[] args) {
		int arr[]= {8,9,7,6,5,4};
		int position = 5;
		int newArr[]=new int[arr.length-1];
		int j=0;
		for(int i=0;i<arr.length;i++) {
			if(i == position) {
				continue;
			}
			newArr[j]=arr[i];
			j++;
		}
        System.out.println(Arrays.toString(newArr));
	}

}
