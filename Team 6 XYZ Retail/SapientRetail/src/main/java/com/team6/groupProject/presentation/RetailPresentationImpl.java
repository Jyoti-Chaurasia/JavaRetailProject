package com.team6.groupProject.presentation;


import java.util.ArrayList;
import java.util.Scanner;

import com.team6.groupProject.client.RetailMain;
import com.team6.groupProject.entitiy.*;
import com.team6.groupProject.exceptions.InadequateQuantityException;
import com.team6.groupProject.exceptions.InvalidIDException;
import com.team6.groupProject.exceptions.NegativeQuantityException;
import com.team6.groupProject.exceptions.ZeroQuantityException;
import com.team6.groupProject.services.RetailServices;
import com.team6.groupProject.services.RetailServicesImpl;

public class RetailPresentationImpl implements RetailPresentation {
	Scanner sc=new Scanner(System.in);
	private RetailServices retailService=new RetailServicesImpl();

	@Override
	public void showMenu() {
		// TODO Auto-generated method stub
		System.out.println("============================================");
		System.out.println("Sapient Retail");
		System.out.println("============================================");
		System.out.println("1. Buy Product");
		System.out.println("2. View Cart");
		System.out.println("3. Generate Bill");
		System.out.println("4. View Transactions");
		System.out.println("5. Exit");
	}
	
	public void showSubMenu() {

		System.out.println("============================================");
		System.out.println("Sapient Retail Products Menu ");
		System.out.println("============================================");
		System.out.println("1. Books");
		System.out.println("2. CDs");
		System.out.println("3. Cosmetics");
		System.out.println("4. Back to Main Menu");
	}

	public void performSubMenu(int choice) {
		
	 switch(choice) {
		
		case 1:
			ArrayList<Book> bookList=retailService.getAllBooks();
			if(bookList!=null && bookList.size()!=0) {
				for(Book books:bookList) {
					System.out.println(books);
				}
			}
			else {
				System.out.println("No Book available right now");
			}
			String bId="";
			try {
			System.out.println("Select Book By ID :");
			bId=sc.next();
			System.out.println("Selected Book Details: \n"+retailService.getBookById(bId));
			
			System.out.println("Quantity :");
			int bookQuantity = sc.nextInt();
			retailService.addProductToCart(bId, bookQuantity);
			}
			catch(InvalidIDException invalidIDException) {
				System.out.println("The ID "+bId+" you have entered is Invalid");
			}
			catch(InadequateQuantityException inadequateQuantityException) {
				System.out.println("Inadequate Quantity");
			}
			catch(NegativeQuantityException negativeQuantityException) {
				System.out.println("Quantity cannot be negative");
			}
			catch(ZeroQuantityException zeroQuantityException) {
				System.out.println("Quantity cannot be zero");
			}
			
			break;
		
		case 2:
			//CDs
			ArrayList<CD> cdList=retailService.getAllCDs();
			if(cdList!=null && cdList.size()!=0) {
				for(CD cds:cdList) {
					System.out.println(cds);
				}
			}
			else {
				System.out.println("No CDs available right now");
			}
			String cdid="";
			try {
			System.out.println("Select CD By ID :");
			cdid=sc.next();
			System.out.println("Selected CD Details: \n"+retailService.getCDById(cdid));
			
			System.out.println("Quantity :");
			int cdQuantity = sc.nextInt();
			retailService.addProductToCart(cdid, cdQuantity);
			}
			catch(InvalidIDException invalidIDException) {
				System.out.println("The ID "+cdid+" you have entered is Invalid");
			}
			catch(InadequateQuantityException inadequateQuantityException) {
				System.out.println("Inadequate Quantity");
			}
			catch(ZeroQuantityException zeroQuantityException) {
				System.out.println("Quantity cannot be zero");
			}
			catch(NegativeQuantityException negativeQuantityException) {
				System.out.println("Quantity cannot be negative");
			}
			break;
			
		case 3:
			//Cosmetics
			ArrayList<Cosmetic> cosmeticList=retailService.getAllCosmetics();
			if(cosmeticList!=null && cosmeticList.size()!=0) {
				for(Cosmetic cosmetics:cosmeticList) {
					System.out.println(cosmetics);
				}
			}
			else {
				System.out.println("No Cosmetics available right now");
			}
			String cId="";
			try {
			System.out.println("Select Cosmetic By ID :");
			cId=sc.next();
			System.out.println("Selected Cosmetic Details: \n"+retailService.getCosmeticById(cId));
			
			System.out.println("Quantity :");
			int cosmeticQuantity = sc.nextInt();
			retailService.addProductToCart(cId, cosmeticQuantity);
			}
			catch(InvalidIDException invalidIDException) {
				System.out.println("The ID "+cId+" you have entered is Invalid");
			}
			catch(InadequateQuantityException inadequateQuantityException) {
				System.out.println("Inadequate Quantity");
			}catch(ZeroQuantityException zeroQuantityException) {
				System.out.println("Quantity cannot be zero");
			}
			catch(NegativeQuantityException negativeQuantityException) {
				System.out.println("Quantity cannot be negative");
			}
				
			break;
		
		default:
			System.out.println("Invalid choice!");
		}

	}
	
	@Override
	public void performMenu(int choice) {
		Scanner scanner = new Scanner(System.in);
		switch(choice) {
		case 1:
			while(true) {
	        	showSubMenu();
	        	System.out.println("Enter Choice : ");
	        	int ch=scanner.nextInt();
	        	if(ch==4) {
	        		break;
	        	}
	        	performSubMenu(ch);
	    	}
			break;
		    
		case 2:
			TemporaryBookCart bookCart = retailService.getBookCart();
			TemporaryCDCart cdCart = retailService.getCDCart();
			TemporaryCosmeticCart cosmeticCart = retailService.getCosmeticCart();
			
			if(bookCart.getItems().size() == 0 && cdCart.getItems().size() == 0 && cosmeticCart.getItems().size() == 0) {
				System.out.println("Cart is empty !");
				break;
			}
			System.out.println("<-------Current cart items ------->");
			if(bookCart.getItems().size() != 0) {
				System.out.println("Books ->"); 
				System.out.println("ID  Quantity");
				System.out.print(bookCart); 
			}
			if(cdCart.getItems().size() != 0) {
				System.out.println("CDs ->");
				System.out.println("ID  Quantity");
				System.out.print(cdCart); 
			}
			if(cosmeticCart.getItems().size() != 0) {
				System.out.println("Cosmetics ->");
				System.out.println("ID  Quantity");
				System.out.print(cosmeticCart); 
			}
			break;
			
		case 3:
			//Generate bill
			ArrayList<BillFields> bookBill = retailService.generateBookBill();
			ArrayList<BillFields> cdBill = retailService.generateCDBill();
			ArrayList<BillFields> cosmeticsBill = retailService.generateCosmeticBill();
			if(bookBill.size() == 0 && cdBill.size() == 0 && cosmeticsBill.size() == 0) {
				System.out.println("Cart is empty");
				break;
			}
			double totalAmount=retailService.totalAmount();
			double tax=retailService.calculateTax();
			System.out.println("======================================================================");
			System.out.println("ID   NAME   UNIT PRICE   QUANTITY   TOTAL PRICE   TAX   NET AMOUNT");
			System.out.println("======================================================================");
			if(bookBill.size() != 0) {
				System.out.println("Books");
				
				for(BillFields field: bookBill) {
					System.out.print(field.getId());
					System.out.print("    ");
					System.out.print(field.getName());
					System.out.print("    ");
					System.out.print(field.getUnitPrice());
					System.out.print("    ");
					System.out.print(field.getQuantity());
					System.out.print("    ");
					System.out.print(field.getTotalPrice());
					System.out.print("    ");
					System.out.print(field.getTax());
					System.out.print("    ");
					System.out.print(field.getNetAmt());
					System.out.println();
				}
				System.out.println("---------------------------------------------------------------------");
			}
			if(cdBill.size() != 0) {
				System.out.println("CDs");
				
				for(BillFields field: cdBill) {
					System.out.print(field.getId());
					System.out.print("    ");
					System.out.print(field.getName());
					System.out.print("    ");
					System.out.print(field.getUnitPrice());
					System.out.print("    ");
					System.out.print(field.getQuantity());
					System.out.print("    ");
					System.out.print(field.getTotalPrice());
					System.out.print("    ");
					System.out.print(field.getTax());
					System.out.print("    ");
					System.out.print(field.getNetAmt());
					System.out.println();
				}
				System.out.println("---------------------------------------------------------------------");
			}
			
			if(cosmeticsBill.size() != 0) {
				System.out.println("Cosmetics");
				
				for(BillFields field: cosmeticsBill) {
					System.out.print(field.getId());
					System.out.print("    ");
					System.out.print(field.getName());
					System.out.print("    ");
					System.out.print(field.getUnitPrice());
					System.out.print("    ");
					System.out.print(field.getQuantity());
					System.out.print("    ");
					System.out.print(field.getTotalPrice());
					System.out.print("    ");
					System.out.print(field.getTax());
					System.out.print("    ");
					System.out.print(field.getNetAmt());
					System.out.println();
				}
				System.out.println("---------------------------------------------------------------------");
			}
			System.out.print("Total Amount(Exclusive tax) : " + retailService.calculateBill());
			System.out.println();
			System.out.print("Tax : "+tax);
			System.out.println();
			System.out.print("Net Amount : " + totalAmount);
			System.out.println();
			System.out.println("Time : " + retailService.getTime());
			retailService.createTransaction(tax, totalAmount);
			retailService.emptyTemporaryCart();
			break;
			
		case 4:
			//View Transactions
			ArrayList<Transaction> transactions = retailService.retrieveTransactions();
			System.out.println("===============================");
			System.out.println("TRANSACTION DETAILS");
			System.out.println("===============================");
			System.out.println("ID |  TAX  | TOTAL AMOUNT");
			System.out.println("--------------------------------");
			for(Transaction transaction: transactions) {
				System.out.print(transaction.getId());
				System.out.print("   ");
				System.out.print(transaction.getTax());
				System.out.print("   ");
				System.out.print(transaction.getTotalAmount());
				System.out.println();
			}
			break;
		
		case 5:
			retailService.emptyTemporaryCart();
			System.out.println("*******************************************");
			System.out.println("Thanks for using retail management system");
			System.out.println("*******************************************");
			System.exit(0);
			break;
		
		default:
			System.out.println("Invalid choice!");
		}
	}
}
