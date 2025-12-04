package com.demo.beans;

import java.time.LocalDate;

import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue("Perishable")
public class PerishableProduct extends Product{
	private LocalDate expdate;

	public PerishableProduct() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PerishableProduct(int pid, String pname, int qty, double price, LocalDate mfgdate,LocalDate expdate) {
		super(pid, pname, qty, price, mfgdate);
		this.expdate = expdate;
		// TODO Auto-generated constructor stub
	}

	public PerishableProduct(LocalDate expdate) {
		super();
		this.expdate = expdate;
	}

	public LocalDate getExpdate() {
		return expdate;
	}

	public void setExpdate(LocalDate expdate) {
		this.expdate = expdate;
	}

	@Override
	public String toString() {
		return super.toString()+ "PerishableProduct [expdate=" + expdate + "]";
	}
	
	

}
