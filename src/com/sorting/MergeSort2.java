package com.sorting;

import java.util.Scanner;

public class MergeSort2 {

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
		
		  int n = mid-left+1;
		  int m = right - mid;
		  int a[] = new int[n];
		  int b[] = new int[m];
		  
		  for(int i=0;i<n;i++) {
			  a[i] = arr[left+i];
		  }
		  
		  for(int j=0;j<m;j++) {
			  b[j] = arr[mid+1+j];
		  }
		  int k=left;
		  int i = 0;
		  int j = 0;
		  
		  while(i<n&&j<m) {
			  if(a[i]<=b[j]) {
				  arr[k++] = a[i++];
			  }else {
				  arr[k++] = b[j++];
			  }
		  }
		  
		  while(i<n) {
			  arr[k++] = a[i++];
		  }
		  while(j<m) {
			  arr[k++] = b[j++];
		  }
		
	  }

}
