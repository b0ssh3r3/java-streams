package com.practice;

public class DSAPractice {

	static void selectionSort(int[] arr) {
		int len = arr.length;
		
		for(int i=0; i<len-1;i++) {
			for(int j=i+1; j<len; j++) {
				System.out.println(j);
			}
		}
		
	}
	
	
	public static void main(String[] args) {
		int[] arr = {23,11,34,21,12,3,5,10};
		
		selectionSort(arr);
		
	}
	
	

}
