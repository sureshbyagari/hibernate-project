package com.hibernate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Id;

@Entity
@Table (name="Product_inf")
public class Product {
	@Id
	@Column (name="Product_id")
	private int pId;
	@Column (name="Product_name")
	private String pName;
	@Column (name="Product_Prize")
	private double Prize;
	public int getpId() {
		return pId;
	}
	public void setpId(int pId) {
		this.pId = pId;
	}
	public String getpName() {
		return pName;
	}
	public void setpName(String pName) {
		this.pName = pName;
	}
	public double getPrize() {
		return Prize;
	}
	public void setPrize(double prize) {
		this.Prize = prize;
	}
	
	

}
