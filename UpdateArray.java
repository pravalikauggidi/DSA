package com.dsa.basic;

import java.util.Arrays;

public class UpdateArray {
	public static void UpdateArray(int arr[], int size,int position,int new Val) {
		if(position<0 || position>=size) {
			System.out.println("invalid positions");
		}
		else {
			arr[position]= newVal;
			System.out.println("updated data :" +position+ " "+newVal);
		}
	}

	public static void main(String[] args) {
		int arr[]= {2,3,4,5,6};
		UpdateArray.UpdateArray(arr,arr.length,3,77);
		System.out.println(Arrays.toString(arr));
		
		

	}

}
