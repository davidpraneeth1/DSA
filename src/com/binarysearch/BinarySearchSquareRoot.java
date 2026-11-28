package com.binarysearch;

import java.util.Scanner;

public class BinarySearchSquareRoot {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value: ");
		int n = sc.nextInt();
		int l=0;
		int r=n;
		int mid=0;
		int ans=-1;
		while(l<=r) {
			mid = (l+r)/2;
			if((mid*mid)<=n) {//Main Logic 4*4 <= 16 || 4*4 <=20
				ans = mid;
				l=mid+1;
			}else {
				r=mid-1;
			}
		}
		System.out.println(ans);

	}

}
