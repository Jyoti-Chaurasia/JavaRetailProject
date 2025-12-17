package com.team6.groupProject.services;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;

import com.team6.groupProject.entitiy.BillFields;
import com.team6.groupProject.entitiy.Book;
import com.team6.groupProject.entitiy.CD;
import com.team6.groupProject.entitiy.Cosmetic;
import com.team6.groupProject.entitiy.Product;
import com.team6.groupProject.entitiy.TemporaryBookCart;
import com.team6.groupProject.entitiy.TemporaryCDCart;
import com.team6.groupProject.entitiy.TemporaryCart;
import com.team6.groupProject.entitiy.TemporaryCosmeticCart;
import com.team6.groupProject.entitiy.TimeStamp;
import com.team6.groupProject.entitiy.Transaction;
import com.team6.groupProject.entitiy.TransactionDetail;
import com.team6.groupProject.entitiy.UpdateEntity;
import com.team6.groupProject.exceptions.InvalidIDException;
import com.team6.groupProject.exceptions.NegativeQuantityException;
import com.team6.groupProject.exceptions.ZeroQuantityException;

public interface RetailServices {
//Services Contract
	//Sneha
	Book getBookById(String bId)throws InvalidIDException;
	CD getCDById(String cdId)throws InvalidIDException;
	Cosmetic getCosmeticById(String cId)throws InvalidIDException;
	
	
	ArrayList<Book> getAllBooks();
	ArrayList<CD> getAllCDs();
	ArrayList<Cosmetic> getAllCosmetics();
	
	//Manan
	Product addProductToCart(String Id, int quantity)throws ZeroQuantityException, NegativeQuantityException;
	
	//Jyoti
	double calculateBill();
	double calculateTax();
	double totalAmount();
	void createTransaction(double tax, double totalAmount);
	ArrayList<Transaction> retrieveTransactions();
	ArrayList<TransactionDetail> retrieveTransactionDetails();

	
	//ChirAG
		//ArrayList<BillFields>generateBill();
		public ArrayList<BillFields> generateBookBill();
		public ArrayList<BillFields> generateCDBill();
		public ArrayList<BillFields> generateCosmeticBill();
		public Timestamp getTime();
		public TemporaryBookCart getBookCart();
		public TemporaryCDCart getCDCart();
		public TemporaryCosmeticCart getCosmeticCart();
		void emptyTemporaryCart();
	
}
