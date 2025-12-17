package com.team6.groupProject.entitiy;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateEntity {

	private String id;
	private String productType;
	private int quantity;
	
	
}
