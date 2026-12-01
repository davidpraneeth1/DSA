package com.sorting;

import java.util.Scanner;

public class PancakeOrFlipSort {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size:");
		int n = sc.nextInt();
		int arr[] = new int[n];
		System.out.print("Enter values:");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		for(int size = n;size>1;size--) {
			int max = 0;
			for(int i=1;i<size;i++) {
				if(arr[i]>arr[max]) {
					max = i;
				}
			}
			int left = 0;
			int right = max;
			while(left<right) {
				int temp = arr[left];
				arr[left] = arr[right];
				arr[right] = temp;
				left++;
				right--;
			}
			left = 0;
			right = size-1;
			while(left<right) {
				int temp = arr[left];
				arr[left] = arr[right];
				arr[right] = temp;
				left++;
				right--;
				
				
			}
		}
		
		System.out.println("Sorted Array:");
		for(int i=0;i<n;i++) {
			
			System.out.print(arr[i]+" ");
		}
		
	}

}
