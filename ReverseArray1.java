package com.dsa.basic;
import java.util.Scanner;
public class ReverseArray1 {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		int [] a= {3,45,9,8};
		for(int i=0;i<=a.length-1;i--) {
			System.out.println(a[i] +" ");
		}
	}

}
