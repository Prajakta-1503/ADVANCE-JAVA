package com.demo.beans;

import java.time.LocalDate;

public class MyProduct {
	private int pid;
	private String pname;
	private int qty;
	private double price;
	private LocalDate mfsdate;
	public MyProduct() {
		super();
	}
	public MyProduct(int pid, String pname, int qty, double price, LocalDate mfsdate) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.qty = qty;
		this.price = price;
		this.mfsdate = mfsdate;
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
	public LocalDate getMfsdate() {
		return mfsdate;
	}
	public void setMfsdate(LocalDate mfsdate) {
		this.mfsdate = mfsdate;
	}
	@Override
	public String toString() {
		return "MyProduct [pid=" + pid + ", pname=" + pname + ", qty=" + qty + ", price=" + price + ", mfsdate="
				+ mfsdate + "]";
	}
	

}
