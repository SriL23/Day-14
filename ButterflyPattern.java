package com.codegnan.Patterns;

public class ButterflyPattern {

	public static void main(String[] args) {
		//upper part of the butterfly pattern
		int row=5;
		for(int i=1;i<=row;i++){//outer for loop 
			for(int j=1;j<=i;j++) {//inner loop 1: print the stars for left
				System.out.print("* ");
			}
			int spaces=2*(row-i);
			for(int j=1;j<=spaces;j++) {//inner loop2: print the spaces left wing and right wing
				System.out.print("  ");
			}for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}//lower part of the butterfly pattern
		for(int i=row;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			int spaces=2*(row-i);
			for(int j=1;j<=spaces;j++) {
				System.out.print("  ");
			}for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
