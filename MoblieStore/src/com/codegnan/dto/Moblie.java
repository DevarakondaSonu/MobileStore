package com.codegnan.dto;

public class Moblie {
	int id;
	String name;
	double rate;
	int stock;
	
	public Moblie() {
		super();
	}

	public Moblie(int id, String name, double rate ,int stock) {
		super();
		this.id = id;
		this.name = name;
		this.rate = rate;
		this.stock=stock;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}
	public int getStock() {
		return stock;
	}

	@Override
	public String toString() {
		return "id=" + id + ", name=" + name + ", rate=" + rate + ", stock=" + stock;
	}

}