package com.binarysearch;

import java.util.Scanner;

public class BinaryMissing {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size:");
		int n = sc.nextInt();
		int arr[] = new int[n-1];
		for(int i=0;i<n-1;i++) {
			arr[i]=sc.nextInt();
			
		}
		int low = 0,high = n-2;
		int ans = n;
		
		while(low<=high) {
			int mid = (low+high)/2;
			if(arr[mid]==mid+1) {
				low=mid+1;
			}else {
				ans = mid+1;
				high = mid-1;
			}
		}
		System.out.println(ans);
		

	}

}
