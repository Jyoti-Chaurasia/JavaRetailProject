package com.team6.groupProject.entitiy;
import java.sql.Date;
import java.sql.Time;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@NoArgsConstructor
@AllArgsConstructor
@Data

public class TransactionDetail {
	private int id;
	private String pid;
	private Time time;
	private Date date;
	private int quantity;
}
