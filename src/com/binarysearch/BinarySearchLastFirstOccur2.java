package com.binarysearch;

import java.util.Scanner;

public class BinarySearchLastFirstOccur2 {

	public static int firstOccurance(int arr[],int key) {
		int low=0,high=arr.length-1;
		int ans=-1;
		while(low<=high) {
			int mid= (low+high)/2;
			if(arr[mid]==key) {
				ans=mid;
				
				high = mid-1; //first occurance;
			}
			else if (arr[mid]<key){
				low = mid+1;
			}else {
				high=mid-1;
			}
		}
		
		return ans;
	}

}
