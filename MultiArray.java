package com.dsa.basic;
import java.util.Scanner;
public class MultiArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int arr[][]= {{12,45,17},{90,34,89},{35,98,90}};
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(arr[i][j]+" ");
			}
		   System.out.println();
		}

	}

}
