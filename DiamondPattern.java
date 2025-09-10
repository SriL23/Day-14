package com.codegnan.Patterns;

public class DiamondPattern {

	public static void main(String[] args) {
		//part 1 upper part of diamond
		int row=5;
		for(int i=1;i<=row;i++) {//outer for loop for rows(1 to 5)
			for(int j=1;j<=row-i;j++) {
				System.out.print("  ");
			}//inner for loop2: print stars
			for(int k=1;k<=2*i-1;k++) {
				System.out.print("* ");
			}
			System.out.println();
		}//lower part of the diamond
		for(int i=row-1;i>=1;i--) {
			for(int j=1;j<=row-i;j++) {
				System.out.print("  ");
			}
			for(int k=1;k<=2*i-1;k++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
