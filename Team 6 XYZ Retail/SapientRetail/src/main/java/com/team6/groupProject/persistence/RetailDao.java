package com.team6.groupProject.persistence;

import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;

import com.team6.groupProject.entitiy.Book;
import com.team6.groupProject.entitiy.CD;
import com.team6.groupProject.entitiy.Cosmetic;
import com.team6.groupProject.entitiy.TemporaryBookCart;
import com.team6.groupProject.entitiy.TemporaryCDCart;
import com.team6.groupProject.entitiy.TemporaryCosmeticCart;
import com.team6.groupProject.entitiy.Transaction;
import com.team6.groupProject.entitiy.TransactionDetail;
import com.team6.groupProject.exceptions.NegativeQuantityException;
import com.team6.groupProject.exceptions.ZeroQuantityException;

public interface RetailDao {
	
	Book getBookById(String bid);
	CD getCDByID(String cdid);
	Cosmetic getCosmeticById(String cid);
	ArrayList<Book> getAllBooks();
	ArrayList<CD> getAllCDs();
	ArrayList<Cosmetic> getAllCosmetics();
	TemporaryBookCart getBookCart();
	TemporaryCDCart getCDCart();
	TemporaryCosmeticCart getCosmeticCart();
	ArrayList<Transaction> getTransactions();
	void updateTransaction(double tax, double totalAmount);
	ArrayList<TransactionDetail> getTransactionDetails();
	void updateTransactionDetail(int id, String pid, Time time, Date date, int quantity);
	void addBookToCart(String id, int quantity)throws ZeroQuantityException, NegativeQuantityException;	
	void addCDToCart(String id, int quantity)throws ZeroQuantityException, NegativeQuantityException;
	void addCosmeticToCart(String id, int quantity)throws ZeroQuantityException, NegativeQuantityException;
	void emptyCart();
}
