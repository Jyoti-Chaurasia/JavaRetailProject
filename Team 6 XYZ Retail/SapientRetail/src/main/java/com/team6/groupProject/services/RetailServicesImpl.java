package com.team6.groupProject.services;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.*;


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
import com.team6.groupProject.exceptions.InadequateQuantityException;
import com.team6.groupProject.exceptions.InvalidIDException;
import com.team6.groupProject.exceptions.NegativeQuantityException;
import com.team6.groupProject.exceptions.ZeroQuantityException;
import com.team6.groupProject.persistence.RetailDao;
import com.team6.groupProject.persistence.RetailDaoImpl;

public class RetailServicesImpl implements RetailServices {
	private RetailDao retailDao=new RetailDaoImpl();

	@Override
	public Book getBookById(String bId) throws InvalidIDException {
		Book book=retailDao.getBookById(bId);
		return book;
	}

	@Override
	public CD getCDById(String cdId)throws InvalidIDException {
		CD cd=retailDao.getCDByID(cdId);
		return cd;
	}

	@Override
	public Cosmetic getCosmeticById(String cId) throws InvalidIDException {
		Cosmetic cosmetic=retailDao.getCosmeticById(cId);
		return cosmetic;
	}

	private Product getProductById(String id) {
        
		if (id.startsWith("B")) {
            return getBookById(id);
        } else if (id.startsWith("CD")) {
            return getCDById(id);
        } else if (id.startsWith("C")) {
            return getCosmeticById(id);
        }
        return null;
    }
	
	
	@Override
	public Product addProductToCart(String Id, int quantity)throws ZeroQuantityException, NegativeQuantityException {
		// Fetch the product by ID
        Product product = getProductById(Id);
        if(product.getQuantity()<quantity) {
        	throw new InadequateQuantityException();
        }
       
 
        //Exception if product not found, to be created
//        if (product == null) {
//            return null;
//        }
        
        // Add the product to the appropriate cart based on its type
        if (product instanceof Book) {
        	retailDao.addBookToCart(Id, quantity);
        } else if (product instanceof CD) {
        	retailDao.addCDToCart(Id, quantity);
        } else if (product instanceof Cosmetic) {
        	retailDao.addCosmeticToCart(Id, quantity);
        }
 
        return null;
	}
	
	@Override
	public double calculateBill() {
		TemporaryBookCart temporaryBookCart=retailDao.getBookCart();
		TemporaryCDCart temporaryCDCart=retailDao.getCDCart();
		TemporaryCosmeticCart temporaryCosmeticCart=retailDao.getCosmeticCart();
		
		Map<String, Integer> cartItems= temporaryBookCart.getItems();
		double amount=0;
		amount = cartItems.entrySet().stream()
			    .mapToDouble(entry -> getBookById(entry.getKey()).getPrice() * entry.getValue())
			    .sum();
		
		cartItems= temporaryCDCart.getItems();
		amount += cartItems.entrySet().stream()
			    .mapToDouble(entry -> getCDById(entry.getKey()).getPrice() * entry.getValue())
			    .sum();
		
		cartItems= temporaryCosmeticCart.getItems();
		amount += cartItems.entrySet().stream()
			    .mapToDouble(entry -> getCosmeticById(entry.getKey()).getPrice() * entry.getValue())
			    .sum();
		
		return amount;
	}


	@Override
	public double calculateTax() {
		TemporaryCDCart temporaryCDCart=retailDao.getCDCart();
		TemporaryCosmeticCart temporaryCosmeticCart=retailDao.getCosmeticCart();
		double amount=0, tax=0;

		Map<String, Integer> cartItems;
		// currently no tax on books
		/*
		TemporaryBookCart temporaryBookCart=retailDao.getBookCart();
		cartItems= temporaryBookCart.getItems();
		amount = cartItems.entrySet().stream()
			    .mapToDouble(entry -> getBookById(entry.getKey()).getPrice() * entry.getValue())
			    .sum();
		tax += 0*amount;
		amount=0;
		*/
		cartItems= temporaryCDCart.getItems();
		amount = cartItems.entrySet().stream()
			    .mapToDouble(entry -> getCDById(entry.getKey()).getPrice() * entry.getValue())
			    .sum();
		tax += 0.1 *amount;
		amount=0;
		
		cartItems= temporaryCosmeticCart.getItems();
		amount = cartItems.entrySet().stream()
			    .mapToDouble(entry -> getCosmeticById(entry.getKey()).getPrice() * entry.getValue())
			    .sum();
		tax += 0.12 *amount;
		
		return tax;
	}

	@Override
	public double totalAmount() {
		return calculateBill() + calculateTax();
	}
	
	@Override
	public void createTransaction(double tax, double totalAmount) {
		retailDao.updateTransaction(tax, totalAmount);
	}
	
	@Override
	public ArrayList<Transaction> retrieveTransactions() {
		return retailDao.getTransactions();
	}
	
	@Override
	public ArrayList<TransactionDetail> retrieveTransactionDetails() {
		return retailDao.getTransactionDetails();
	}
	
	@Override
	public ArrayList<BillFields> generateBookBill(){
		ArrayList<BillFields> bookBill = new ArrayList<>();
		TemporaryBookCart temporaryBookCart = retailDao.getBookCart();
		Map<String, Integer> booksCart = temporaryBookCart.getItems();
		for(String bId : booksCart.keySet()) {
			Book tempBook = getBookById(bId);
			BillFields book = new BillFields();
			book.setId(bId);
			book.setName(tempBook.getName());
			book.setUnitPrice(tempBook.getPrice());
			book.setQuantity(booksCart.get(bId));
			book.setTotalPrice(tempBook.getPrice()*booksCart.get(bId));
			book.setTax(0);
			book.setNetAmt(book.getTotalPrice());
			bookBill.add(book);
		}
		return bookBill;
	}

	
	@Override
	public ArrayList<BillFields> generateCDBill() {
		ArrayList<BillFields> cdBill = new ArrayList<>();
		TemporaryCDCart temporaryCDCart = retailDao.getCDCart();
		Map<String, Integer> cdsCart = temporaryCDCart.getItems();
		for(String cdId : cdsCart.keySet()) {
			CD tempCD = getCDById(cdId);
			BillFields cd = new BillFields();
			cd.setId(cdId);
			cd.setName(tempCD.getName());
			cd.setUnitPrice(tempCD.getPrice());
			cd.setQuantity(cdsCart.get(cdId));
			cd.setTotalPrice(tempCD.getPrice()*cdsCart.get(cdId));
			
			cd.setTax((tempCD.getPrice()*cdsCart.get(cdId))*0.1);
			cd.setNetAmt(cd.getTax()+cd.getTotalPrice());
			cdBill.add(cd);
		}
		return cdBill;
	}
	
	@Override
	public ArrayList<BillFields> generateCosmeticBill() {
		// TODO Auto-generated method stub
		ArrayList<BillFields> cosmeticsBill = new ArrayList<>();
		TemporaryCosmeticCart temporaryCosmeticCart = retailDao.getCosmeticCart();
		Map<String, Integer> cosmeticsCart = temporaryCosmeticCart.getItems();
		for(String cId : cosmeticsCart.keySet()) {
			Cosmetic tempC = getCosmeticById(cId);
			BillFields c = new BillFields();
			c.setId(cId);
			c.setName(tempC.getName());
			c.setUnitPrice(tempC.getPrice());
			c.setQuantity(cosmeticsCart.get(cId));
			c.setTotalPrice(tempC.getPrice()*cosmeticsCart.get(cId));
			c.setTax((tempC.getPrice()*cosmeticsCart.get(cId))*0.12);
			c.setNetAmt(c.getTax()+c.getTotalPrice());
			cosmeticsBill.add(c);
		}
		return cosmeticsBill;
	}
	/*
	@Override
	public ArrayList<TemporaryCart> generateBill(){
		ArrayList<TemporaryCart> carts = new ArrayList<>();
		RetailDao retailDao = new RetailDaoImpl();
		carts.add(0,retailDao.getBookCart());
		carts.add(1,retailDao.getCDCart());
		carts.add(2,retailDao.getCosmeticCart());
		return carts;
	}
	*/
	

	@Override
	public ArrayList<Book> getAllBooks() {
		// TODO Auto-generated method stub
		return retailDao.getAllBooks();
	}

	@Override
	public ArrayList<CD> getAllCDs() {
		// TODO Auto-generated method stub
		return retailDao.getAllCDs();
	}

	@Override
	public ArrayList<Cosmetic> getAllCosmetics() {
		// TODO Auto-generated method stub
		return retailDao.getAllCosmetics();
	}


	@Override
	public Timestamp getTime() {
		Timestamp timeStamp = new Timestamp(System.currentTimeMillis());
		return timeStamp;
	}
	
	
	@Override
	public void emptyTemporaryCart() {
		retailDao.emptyCart();
	}
	
	@Override
	public TemporaryBookCart getBookCart() {
		// TODO Auto-generated method stub
		return retailDao.getBookCart();
	}

	@Override
	public TemporaryCDCart getCDCart() {
		// TODO Auto-generated method stub
		return retailDao.getCDCart();
	}

	@Override
	public TemporaryCosmeticCart getCosmeticCart() {
		// TODO Auto-generated method stub
		return retailDao.getCosmeticCart();
	}
	
}
