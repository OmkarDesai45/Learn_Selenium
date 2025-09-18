package com.sales;

import java.util.Scanner;

public class WelcomeProgram {
	public static void addition(int a, int b) {
		System.out.println("Addition : " + (a + b));
	}

	public static void substract(int a, int b) {
		System.out.println("Substraction : " + (a - b));
	}

	public static void multiply(int a, int b) {
		System.out.println("Multiplication : " + (a * b));
	}

	public static String returnName(String name) {
		return "Hello " + name + " sir!";
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String ch = "y";
		System.out.println("Enter name: ");
		String firstName = sc.next();
		System.out.println(WelcomeProgram.returnName(firstName));
		try {
			while (ch.equals("y") || ch.equals("y")) {
				System.out.println("Would you like to continue (y/n) : ");
				ch = sc.next();
				if (ch.equals("y") || ch.equals("y")) {
					System.out.println(
							"Would you like perform (Enter Number)\n1. Addition\n2. Substraction\n3. Multiplication");
					int action = sc.nextInt();
					int num1, num2;
					switch (action) {
					case 1:
						System.out.println("Enter Num 1: ");
						num1 = sc.nextInt();
						System.out.println("Enter Num 2: ");
						num2 = sc.nextInt();
						WelcomeProgram.addition(num1, num2);
						break;
					case 2:
						System.out.println("Enter Num 1: ");
						num1 = sc.nextInt();
						System.out.println("Enter Num 2: ");
						num2 = sc.nextInt();
						WelcomeProgram.substract(num1, num2);
						break;
					case 3:
						System.out.println("Enter Num 1: ");
						num1 = sc.nextInt();
						System.out.println("Enter Num 2: ");
						num2 = sc.nextInt();
						WelcomeProgram.multiply(num1, num2);
						break;
					default:
						System.out.println("Enter Valid Number of Action:");
						break;
					}
				} else {
					break;
				}
			}
			System.out.println("Thank You!");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			sc.close();
		}
	}
}
