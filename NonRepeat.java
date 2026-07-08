package com.dsa.basic;

public class NonRepeat {

	public static void main(String[] args) {
		String s = "developer";
		int[] freq=new int[26];
		for(char c:s.toCharArray()) {
			freq[c-'a']++;
		}
		for(char c:s.toCharArray()) {
			if(freq[c-'a']==1) {
				System.out.println("charter is :"+c);
				break;
			}
		}

	}

}
