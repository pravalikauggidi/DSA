package com.dsa.basic;
import java.util.Scanner;
public class MinimumArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int  arr[]= {34,87,76,90};
		int MinimumArray = arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]< MinimumArray)
			{
				MinimumArray = arr[i];
			}
		}
		System.out.println("MinimumArray="+ MinimumArray);

	}

}
