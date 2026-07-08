package com.dsa.basic;

public class ValidPalindrome {
 public static boolean isValid(String s) {
	 String cleaned="";
	 for(int i=0;i<s.length();i++) {
		 char c=s.charAt(i);
		 if(Character.isLetterOrDigit(c)) {
			 cleaned=cleaned+Character.toLowerCase(c);
		 }
	 }
	 String reverse="";
	 for(int i=cleaned.length()-1;i>=0;i--) {
		 reverse=reverse+cleaned.charAt(i);
	 }
	 return cleaned.equals(reverse);
 }
	public static void main(String[] args) {
		String s = "A man, a plan,a canal:Panama";
		System.out.println(isValid(s));

	}

}
