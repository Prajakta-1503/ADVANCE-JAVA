package com.demo.beans;

import javax.persistence.Column;
import javax.persistence.Entity;
//import javax.persistence.Embeddable;
//import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;


@Entity
@Table(name = "Faculty11")
public class Faculty {
	
	@Id
	private int fid ;
	@Column(name="Name")
	private String fname;
	private String fSpez;
	@OneToOne(mappedBy="fac")
	private Course cor1;
	public Faculty(int fid, String fname, String fSpez, Course cor1) {
		super();
		this.fid = fid;
		this.fname = fname;
		this.fSpez = fSpez;
		this.cor1 = cor1;
	}
	
	public Faculty() {
		super();
	}
	public Faculty(int fid, String fname, String fSpez) {
		super();
		this.fid = fid;
		this.fname = fname;
		this.fSpez = fSpez;
	}

	public int getFid() {
		return fid;
	}
	public void setFid(int fid) {
		this.fid = fid;
	}
	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getfSpez() {
		return fSpez;
	}
	
	public void setfSpez(String fSpez) {
		this.fSpez = fSpez;
	}

	public Course getCor1() {
		return cor1;
	}

	public void setCor1(Course cor1) {
		this.cor1 = cor1;
	}
	@Override
	public String toString() {
		return "Faculty [fid=" + fid + ", fname=" + fname + ", fSpez=" + fSpez + "]";
	}




	
	
}