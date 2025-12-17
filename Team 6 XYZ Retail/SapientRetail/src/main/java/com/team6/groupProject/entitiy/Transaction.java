package com.team6.groupProject.entitiy;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Transaction {
	private String id;
	private double tax;
	private double totalAmount;
	
	@Override
	public String toString() { return "Transaction {id='" + getId() + "', Tax='" + getTax() + "', Total Amount='" + getTotalAmount() + "}"; }

}
