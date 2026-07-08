package com.dsa.basic;
import java.util.Scanner;
public class InsertArray {

	public static void main(String[] args) {
		int Array[] = {1,8,3,9,2,47};
		int position = 3;
		int element = 88;
		/// creating the new array 
		int newArray[]= new int[Array.length+1];
		// insert the value upto position
		for(int i=0;i<position;i++) {
			newArray[i]=Array[i];
		}
		//insert element specific element  
		newArray[position]=element;
		//insert remaining values insisde new Array
		for(int i=position;i<Array.length;i++) {
			newArray[i+1]=Array[i];
		}
		System.out.println("old Array:" +Arrays.toString(Array));
		System.out.println("new Array:" +Arrays.toString(newArray));
		
	}

}
