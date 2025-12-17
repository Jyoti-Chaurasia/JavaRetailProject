package com.team6.groupProject.entitiy;

public class BillFields {
	
	//Book(Id,Name, UnitPrice, Quantity, total price, tax, net amount)
	//CD(Id,Name, UnitPrice, Quantity, total price, tax, net amount)
	//Cosmetic(Id,Name, UnitPrice, Quantity, total price, tax, net amount)
	
	
	private String Id, Name;
	private int Quantity;
	private double UnitPrice, TotalPrice, Tax, NetAmt;
	public String getId() {
		return Id;
	}
	public void setId(String id) {
		Id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public int getQuantity() {
		return Quantity;
	}
	public void setQuantity(int quantity) {
		Quantity = quantity;
	}
	public double getUnitPrice() {
		return UnitPrice;
	}
	public void setUnitPrice(double unitPrice) {
		UnitPrice = unitPrice;
	}
	public double getTotalPrice() {
		return TotalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		TotalPrice = totalPrice;
	}
	public double getTax() {
		return Tax;
	}
	public void setTax(double tax) {
		Tax = tax;
	}
	public double getNetAmt() {
		return NetAmt;
	}
	public void setNetAmt(double netAmt) {
		NetAmt = netAmt;
	}
	
	
}
