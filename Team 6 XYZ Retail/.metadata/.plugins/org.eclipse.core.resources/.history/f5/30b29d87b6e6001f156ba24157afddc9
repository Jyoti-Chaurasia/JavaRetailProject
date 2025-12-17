package com.team6.groupProject.entitiy;

import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor

public class Book extends Product {
	private String author;
	private String publication;
	
	public Book(String id, String name, String author, String publication, double price, int quantity) {
		super(id,name,price,quantity);
		this.author=author;
		this.publication=publication;
	}
	
	@Override
	public String toString() { return "Book{id='" + getId() + "', name='" + getName() + "', author='" + author + "', publication='" + publication + "', price=" + getPrice() + ", quantity=" + getQuantity() + "}"; }

}
