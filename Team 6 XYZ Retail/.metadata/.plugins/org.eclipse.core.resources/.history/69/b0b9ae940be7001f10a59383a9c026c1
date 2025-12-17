package com.team6.groupProject.entitiy;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor

public class CD extends Product {

	private String singer;
	
	public CD(String id, String name, String singer, double price, int quantity) {
		super(id,name,price,quantity);
		this.singer= singer;
	}

	@Override
	public String toString() { return "CD{id='" + getId() + "', name='" + getName() + "', singer='" + singer + "', price=" + getPrice() + ", quantity=" + getQuantity() + "}"; }

}
