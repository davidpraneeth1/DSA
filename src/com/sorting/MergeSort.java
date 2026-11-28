package com.sorting;

import java.util.Scanner;

public class MergeSort {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size:");
		int n = sc.nextInt();
		int arr[] = new int[n];
		System.out.print("Enter values:");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		mergeSort(arr,0,arr.length-1);
		
		
		System.out.print("Sorted array :");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
		

	}

	  static void mergeSort(int[] arr, int left, int right) {
		if(left<right) {
			int mid = left +(right-left)/2;
			mergeSort(arr,left,mid);
			mergeSort(arr,mid+1,right);
			merge(arr,left,mid,right);
		}
		
	}

	  static void merge(int[] arr, int left, int mid, int right) {
		
		  int temp[] = new int[right-left+1];
		  int k=0;
		  int i = left;
		  int j = mid+1;
		  
		  while(i<=mid&&j<=right) {
			  if(arr[i]<arr[j]) {
				  temp[k++] = arr[i++];
			  }else {
				  temp[k++] = arr[j++];
			  }
		  }
		  
		  while(i<=mid) {
			  temp[k++] = arr[i++];
		  }
		  while(j<=right) {
			  temp[k++] = arr[j++];
		  }
		  for(int x = 0;x<temp.length;x++) {
			  arr[left+x] = temp[x];
		  }
		
	  }

}
