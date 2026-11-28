package com.binarysearch;

import java.util.Scanner;

public class BinaryCount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size:");
		int n = sc.nextInt();
		
		int arr[] = new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("enter the key:");
		int key = sc.nextInt();
		int first = BinarySearchLastFirstOccur.lastOccurance(arr, key);
		int last = BinarySearchLastFirstOccur2.firstOccurance(arr, key);
		System.out.println((first-last)+1);

	}

}
