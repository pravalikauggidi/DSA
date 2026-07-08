package com.dsa.basic;

public class Rotatedsorted {

	public static void main(String[] args) {
		int arr[]= {4,5,6,7,0,1,2};
		int low =0;
		int high=arr.length-1;
		int target = 0;
		while(low<=mid) {
			int mid=(low+high)/2;
			if(arr[mid]==target) {
				high = mid-1;
			}else {
				low=mid+1;
			}
		}
		else if()
	}

}