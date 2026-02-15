package com.vcube.springapp02;

public class Product {
	int pid;
	String pname;
	int qty;
	double price;
	
	Product(int pid,double price){
		this.pid=pid;
		this.price=price;
	}
	Product(int qty,String pname){
		this.qty=qty;
		this.pname=pname;
	}
	
	Product(){
		System.out.println("no arg constuctor");
	}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	

}
