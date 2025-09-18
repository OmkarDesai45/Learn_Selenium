package com.sales;

import java.util.ArrayList;
import java.util.List;

public class CollectionFramework {
	public static void main(String[] args) {
		List<Utility> list = new ArrayList<>();
		Utility employee1 = new Utility("101", "Ganesh", "QA");
		list.add(employee1);
		list.add(new Utility("102", "Karan", "Lead Manager"));
		list.add(new Utility("103", "Vitthu Bhau", "COE"));
		
		for(Utility emp:list) {
			System.out.println("EmpID: "+emp.getEmpId());
			System.out.println("Name: "+emp.getName());
			System.out.println("Dept: "+emp.getDept());
			System.out.println("*****************************");
		}
		System.out.println("Remove Operation");
		list.remove(1);
		for(Utility emp:list) {
			System.out.println("EmpID: "+emp.getEmpId());
			System.out.println("Name: "+emp.getName());
			System.out.println("Dept: "+emp.getDept());
			System.out.println("*****************************");
		}
		System.out.println("Insert In Between");
		list.add(1, new Utility("104", "Sushant", "Scientist"));
		for(Utility emp:list) {
			System.out.println("EmpID: "+emp.getEmpId());
			System.out.println("Name: "+emp.getName());
			System.out.println("Dept: "+emp.getDept());
			System.out.println("*****************************");
		}
//		System.out.println(list.stream().count());
	}
}
