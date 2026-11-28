package com.spiral;
import java.util.*;
public class AntiClockWiseSpiral {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number:");
		int n = scan.nextInt();
		int num = 1;
		int top = 0,left = 0;
		int bottom = n-1,right = n-1;
		
		int [][] a = new int[n][n];
		
		while(top<=bottom && left<=right) {//Base condition
			
			for(int j=right;j>=left;j--) {//r->l
				a[top][j] = num++;
			}
			top++;
			
			for(int i=top;i<=bottom;i++) {//l--T->B
				a[i][left]=num++;
			}
			left++;
			
			for(int j=left;j<=right;j++) {//l->r
				a[bottom][j] = num++;
			}
			bottom--;
			
			for(int i=bottom;i>=top;i--) {//r---B->T
				a[i][right]=num++;
			}
			right--;
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(a[i][j]+"\t");
			}
			System.out.println();
		}
		

	}

}
