package com.sales;

public abstract class RBI {
	
	private int apiKey = 8080;
	
	public int getApiKey() {
		return apiKey;
	}

	public void setApiKey(int apiKey) {
		this.apiKey = apiKey;
	}

	public void account() {
		System.out.println("Account is created.");
	}

	public void loan() {
		System.out.println("Loan is approved.");
	}

	abstract void interest();
}
