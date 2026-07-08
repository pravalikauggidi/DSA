package com.dsa.basic;

public class Firsteven {

	public static void main(String[] args) {
		int nums [] = {23,78,90,15,45,19};
		for(int num:nums) {
			if(num%2==0) {
				System.out.println("first even :"+num);
				return;
				}
		}
		System.out.println("Not Found");

	}

}
