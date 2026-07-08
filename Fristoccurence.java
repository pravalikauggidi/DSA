package com.dsa.basic;

public class Fristoccurence {

	public static void main(String[] args) {
	      int arr[]= {1,2,2,2,2,2,2,2,2,2,2,2,3,5,6};
	      int low =0;
	      int high=arr.length-1;
	      int target =2;
	      int first =-1;
	      while(low<=high) {
	    	  int mid = (low+high)/2;
	    	  if(arr[mid]==target) {
	    		  first = mid;
	    		  high = mid-1;
	    		  
	    	  }
	    	  else if(arr[mid]>target){
	    		  high = mid-1;
	    	  }
	    	  else{
	    		  low = mid+1;
	    	  }
	      }
	      System.out.println("first occurence :"+first);
	} 
}
