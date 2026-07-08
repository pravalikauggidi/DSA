package com.dsa.basic;
import java.util.Scanner;
public class SumArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int []a=new int[5];
		int Sum = 0;
		for(int i=0;i<a.length;i++) {
			Sum = Sum + i;
			
		}
		System.out.println(Sum);

	}

}
