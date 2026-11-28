package com.sorting;

import java.util.Scanner;

public class SelectionSort {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size:");
		int n = sc.nextInt();
		int temp=-1;
		int arr[] = new int[n];
		System.out.print("Enter values:");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<n-1;i++) {//this i loop is for used to place i index and swaping
			int min = i;
			for(int j=i+1;j<n;j++) {
				if(arr[j]<arr[min]) {//J loop is used for finding minimum value
					min = j;
				}
			}
				temp = arr[min];//if the element is minimum than others swap or the same						//element is swaped becoz min = i initially!!
				arr[min] = arr[i];
				arr[i] = temp;
			
		}
		System.out.println("Selection Sorted Array:");
		for(int i=0;i<n;i++) {
			
			System.out.print(arr[i]+" ");
		}
		

	}

}
