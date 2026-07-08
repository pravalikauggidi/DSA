package com.dsa.basic;
import java.util.Scanner;
public class MaximumArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int  arr[]= {34,87,76,90};
		int MaximumArray = arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]> MaximumArray)
			{
				MaximumArray = arr[i];
			}
		}
		System.out.println("MaximumArray="+ MaximumArray);

	}

}
