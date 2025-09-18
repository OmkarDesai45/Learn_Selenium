package com.sales;

public class SBI extends RBI{

	@Override
	void interest() {
		System.out.println("Interest is 10%");
	}
	
	public static void main(String[] args) {
		SBI sbi = new SBI();
		sbi.account();
		sbi.loan();
		sbi.interest();
		//sbi.setApiKey(200);
		System.out.println(sbi.getApiKey());
	}
}
