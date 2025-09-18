package com.sales;

public class Employees {
	public static void main(String[] args) {
		
		int arr[] = {10000, 20000, 30000, 40000, 50000};
		int j=0;
		System.out.println("Enhanced For Loop:");
		for(int salary:arr){
			System.out.println("Salary of "+(j+1)+" Employee "+salary);
			j++;
		}
		System.out.println("\nSimple For Loop:");
		for(int i=0;i<arr.length;i++) {
			System.out.println("Salary of "+(i+1)+" Employee "+arr[i]);
		}
		System.out.println("\nWhile Loop:");
		int num=0;
		while(num<arr.length) {
			System.out.println("Salary of "+(num+1)+" Employee "+arr[num]);
			num++;
		}
		System.out.println("\nDo While Loop:");
		int number=0;
		do {
			System.out.println("Salary of "+(number+1)+" Employee "+arr[number]);
			number++;
		}while(number<arr.length);
	}
}
