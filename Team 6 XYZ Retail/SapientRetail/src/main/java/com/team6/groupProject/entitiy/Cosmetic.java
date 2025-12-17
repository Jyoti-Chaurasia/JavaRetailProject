package com.team6.groupProject.entitiy;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor

public class Cosmetic extends Product {
	private String brand;
	
	public Cosmetic(String id, String name, String brand, double price, int quantity ) {
		super(id,name,price,quantity);
		this.brand=brand;
	}
	
	@Override
	public String toString() { return "Cosmetic{id='" + getId() + "', name='" + getName() + "', brand='" + brand + "', price=" + getPrice() + ", quantity=" + getQuantity() + "}"; }

}