package com.dsa.basic;

public class Searchinsert {

	public static void main(String[] args) {
		int arr[]= {1,3,4,6};
		int low=0;
		int high=arr.length-1;
		int target =4;
		while(low<=high) {
			int mid= (low+high)/2;
			if(arr[mid]==target) {
				System.out.println("found :"+mid);
				return;
			}
			else if(target<arr[mid]) {
				high = mid-1;
			}
			else {
				low = mid+1;
			}
		}
       System.out.println("found at :"+low);
	}

}
