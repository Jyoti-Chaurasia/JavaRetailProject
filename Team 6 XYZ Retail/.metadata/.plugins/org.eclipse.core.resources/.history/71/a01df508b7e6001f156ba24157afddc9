package com.team6.groupProject.entitiy;
import java.util.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor 

public class TemporaryCosmeticCart {
	
	private Map<String, Integer> items = new HashMap<>();
	
	 // Method to add/update items
    public void addItem(String productId, int quantity) {
        items.put(productId, items.getOrDefault(productId, 0) + quantity);
    }

    // Method to remove an item
    public void removeItem(String productId) {
        items.remove(productId);
    }
}