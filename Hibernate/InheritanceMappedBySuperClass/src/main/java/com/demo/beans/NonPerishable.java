package com.demo.beans;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name="NonPerishable")
public class NonPerishable extends Product{
	private int garentee;

	public NonPerishable() {
		super();
		// TODO Auto-generated constructor stub
	}

	public NonPerishable(int pid, String pname, int qty, double price, LocalDate mfgdate,int garentee) {
		super(pid, pname, qty, price, mfgdate);
		this.garentee=garentee;
		// TODO Auto-generated constructor stub
	}

	public NonPerishable(int garentee) {
		super();
		this.garentee = garentee;
	}

	public int getGarentee() {
		return garentee;
	}

	public void setGarentee(int garentee) {
		this.garentee = garentee;
	}

	@Override
	public String toString() {
		return super.toString()+"NonPerishable [garentee=" + garentee + "]";
	}
	
	

}
