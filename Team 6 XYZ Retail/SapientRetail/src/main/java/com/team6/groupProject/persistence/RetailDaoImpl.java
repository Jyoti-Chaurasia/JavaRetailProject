package com.team6.groupProject.persistence;
import static com.team6.groupProject.persistence.Password.password;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Map;
import java.sql.Date;
import java.sql.Time;

import com.team6.groupProject.entitiy.BillFields;
import com.team6.groupProject.entitiy.Book;
import com.team6.groupProject.entitiy.CD;
import com.team6.groupProject.entitiy.Cosmetic;
import com.team6.groupProject.entitiy.TemporaryBookCart;
import com.team6.groupProject.entitiy.TemporaryCDCart;
import com.team6.groupProject.entitiy.TemporaryCosmeticCart;
import com.team6.groupProject.entitiy.Transaction;
import com.team6.groupProject.entitiy.TransactionDetail;
import com.team6.groupProject.exceptions.InvalidIDException;
import com.team6.groupProject.exceptions.NegativeQuantityException;
import com.team6.groupProject.exceptions.ZeroQuantityException;

public class RetailDaoImpl implements RetailDao{

	public RetailDaoImpl() {
		
	}

	@Override
	public Book getBookById(String bid) {
		PreparedStatement preparedStatement=null;
    	Book book=null;
		try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/products",
    					"root", 
    					password);
    			) {
				
			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("SELECT * FROM BOOKS WHERE BID=?");
			preparedStatement.setString(1, bid);
			
			ResultSet resultSet= preparedStatement.executeQuery();
			
			if(resultSet.next()) {
				String id=resultSet.getString("BID");
				String name=resultSet.getString("NAME");
				String author=resultSet.getString("AUTHOR");
				String publication=resultSet.getString("PUBLICATION");
				double price=resultSet.getDouble("PRICE");
				int quantity=resultSet.getInt("QUANTITY");
				
				book=new Book(id,name,author,publication,price,quantity);
				
			}
			if(book==null) {
				throw new InvalidIDException();
			}
			
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return book;
	}

	

	@Override
	public CD getCDByID(String cdid) {
		PreparedStatement preparedStatement=null;
    	CD cd=null;
		try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/products",
    					"root", 
    					password);
    			) {
				
			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("SELECT * FROM CDS WHERE CDID=?");
			preparedStatement.setString(1, cdid);
			
			ResultSet resultSet= preparedStatement.executeQuery();
			
			if(resultSet.next()) {
				String id=resultSet.getString("CDID");
				String name=resultSet.getString("NAME");
				String singer=resultSet.getString("SINGER");
				double price=resultSet.getDouble("PRICE");
				int quantity=resultSet.getInt("QUANTITY");
				
				cd=new CD(id,name,singer,price,quantity);
				
			}
			if(cd==null) {
				throw new InvalidIDException();
			}
			
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return cd;
	}


	@Override
	public Cosmetic getCosmeticById(String cid) {
		PreparedStatement preparedStatement=null;
    	Cosmetic cosmetic=null;
		try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/products",
    					"root", 
    					password);
    			) {
				
			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("SELECT * FROM COSMETICS WHERE CID=?");
			preparedStatement.setString(1, cid);
			
			ResultSet resultSet= preparedStatement.executeQuery();
			
			if(resultSet.next()) {
				String id=resultSet.getString("CID");
				String name=resultSet.getString("NAME");
				String brand=resultSet.getString("BRAND");
				double price=resultSet.getDouble("PRICE");
				int quantity=resultSet.getInt("QUANTITY");
				
				cosmetic=new Cosmetic(id,name,brand,price,quantity);
				
			}
			if(cosmetic==null) {
				throw new InvalidIDException();
			}
			
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return cosmetic;
	}
	

	@Override
	public ArrayList<Book> getAllBooks() {
		ArrayList<Book> bookList=new ArrayList<Book>();
		PreparedStatement preparedStatement=null;
		try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/products",
    					"root", 
    					password);
    			) {
				
			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("SELECT * FROM BOOKS");

			
			ResultSet resultSet= preparedStatement.executeQuery();
			
			while(resultSet.next()) {
				String id=resultSet.getString("BID");
				String name=resultSet.getString("NAME");
				String author=resultSet.getString("AUTHOR");
				String publication=resultSet.getString("PUBLICATION");
				double price=resultSet.getDouble("PRICE");
				int quantity=resultSet.getInt("QUANTITY");
				Book book=new Book(id,name,author,publication,price,quantity);
				bookList.add(book);
			}
			return bookList;
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	
	@Override
	public ArrayList<CD> getAllCDs() {
		// TODO Auto-generated method stub
		//return null;
		ArrayList<CD> cdList=new ArrayList<CD>();
		PreparedStatement preparedStatement=null;
		try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/products",
    					"root", 
    					password);
    			) {
				
			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("SELECT * FROM CDS");

			
			ResultSet resultSet= preparedStatement.executeQuery();
			
			while(resultSet.next()) {
				String id=resultSet.getString("CDID");
				String name=resultSet.getString("NAME");
				String singer=resultSet.getString("SINGER");
				double price=resultSet.getDouble("PRICE");
				int quantity=resultSet.getInt("QUANTITY");
				CD cd=new CD(id,name,singer,price,quantity);
				cdList.add(cd);
			}
			return cdList;
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}
	

	@Override
	public ArrayList<Cosmetic> getAllCosmetics() {
		ArrayList<Cosmetic> cosmeticList=new ArrayList<Cosmetic>();
		PreparedStatement preparedStatement=null;
		try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/products",
    					"root", 
    					password);
    			) {
				
			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("SELECT * FROM COSMETICS");

			
			ResultSet resultSet= preparedStatement.executeQuery();
			
			while(resultSet.next()) {
				String id=resultSet.getString("CID");
				String name=resultSet.getString("NAME");
				String brand=resultSet.getString("BRAND");
				double price=resultSet.getDouble("PRICE");
				int quantity=resultSet.getInt("QUANTITY");
				Cosmetic cosmetic=new Cosmetic(id,name,brand,price,quantity);
				cosmeticList.add(cosmetic);
			}
			return cosmeticList;
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	
	@Override
	public void addBookToCart(String id, int quantity)throws ZeroQuantityException, NegativeQuantityException {
		
	    // 1. Add the book to the temporary cart - maintaining HashMap of (book,quantity)
//	    TemporaryBookCart temporaryBookCart = new TemporaryBookCart();
//	    temporaryBookCart.addItem(id, quantity);
//	    
	    // 2. Add the book to temporary cart
		if(quantity == 0) {
			throw new ZeroQuantityException();
		}
		if(quantity < 0) {
			throw new NegativeQuantityException();
		}
		PreparedStatement preparedStatement1=null;
    	try(Connection connection=DriverManager.getConnection(
    			"jdbc:mysql://127.0.0.1:3306/cart","root", password);
    			) {

			Class.forName("com.mysql.cj.jdbc.Driver");
			String query = "INSERT INTO BookCart (BID, quantity) " +
                    "VALUES (?, ?) " +
                    "ON DUPLICATE KEY UPDATE quantity = quantity + ?";
			preparedStatement1=connection.prepareStatement(query);	
			preparedStatement1.setString(1, id);
			preparedStatement1.setInt(2, quantity);
			preparedStatement1.setInt(3, quantity);
			preparedStatement1.executeUpdate();
			
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
 
	    // 3. Update the quantity in the main `BOOKS` table in the database
	    try (Connection connection = DriverManager.getConnection(
	            "jdbc:mysql://127.0.0.1:3306/products", "root", password)) {
 
	        // Update the book's quantity in the database
	        String updateQuery = "UPDATE BOOKS SET QUANTITY = QUANTITY - ? WHERE BID = ?";
	        PreparedStatement preparedStatement2 = connection.prepareStatement(updateQuery);
	        preparedStatement2.setInt(1, quantity);  // Subtract quantity from the existing quantity in the DB
	        preparedStatement2.setString(2, id); // Set the book ID
	        int rowsAffected = preparedStatement2.executeUpdate();
 
	        if (rowsAffected > 0) {
	            System.out.println("Book added to cart and database updated.");
	        } else {
	            System.out.println("Failed to update book quantity in database.");
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    
	    
	    
	    //
	    /*
	     
	     
	
	     
	     
	      */
	    
	}
 
	
	public void addCDToCart(String id, int quantity) throws ZeroQuantityException, NegativeQuantityException{
		
		// 1. Add the book to the temporary cart - maintaining HashMap of (CD,quantity)
//	    TemporaryCDCart temporaryCDCart = new TemporaryCDCart();
//	    temporaryCDCart.addItem(id, quantity);
	    
	    // 2. Update the quantity in the main `CDs` table in the database
	    
		if(quantity == 0) {
			throw new ZeroQuantityException();
		}
		if(quantity < 0) {
			throw new NegativeQuantityException();
		}
		
		
	    PreparedStatement preparedStatement1=null;
    	try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/cart",
    					"root", 
    					password);
    			) {

			Class.forName("com.mysql.cj.jdbc.Driver");
			String query = "INSERT INTO CDCart (CDID, quantity) " +
                    "VALUES (?, ?) " +
                    "ON DUPLICATE KEY UPDATE quantity = quantity + ?";
			preparedStatement1=connection.prepareStatement(query);	
			preparedStatement1.setString(1, id);
			preparedStatement1.setInt(2, quantity);
			preparedStatement1.setInt(3, quantity);
			preparedStatement1.executeUpdate();
			
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
 
	    
	    
	    try (Connection connection = DriverManager.getConnection(
	            "jdbc:mysql://127.0.0.1:3306/products", "root", password)) {
 
	        // Update the CD's quantity in the database
	        String updateQuery = "UPDATE CDS SET QUANTITY = QUANTITY - ? WHERE CDID = ?";
	        PreparedStatement preparedStatement = connection.prepareStatement(updateQuery);
	        preparedStatement.setInt(1, quantity);  
	        preparedStatement.setString(2, id);
	        int rowsAffected = preparedStatement.executeUpdate();
 
	        if (rowsAffected > 0) {
	            System.out.println("CD added to cart and database updated.");
	        } else {
	            System.out.println("Failed to update CD quantity in database.");
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	public void addCosmeticToCart(String id, int quantity)throws ZeroQuantityException, NegativeQuantityException {
		
	    // 1. Add the cosmetic to the temporary cart - maintaining a HashMap of (Cosmetic, quantity)
//	    TemporaryCosmeticCart temporaryCosmeticCart = new TemporaryCosmeticCart();
//	    temporaryCosmeticCart.addItem(id, quantity);
//	    
	    // 2. Update the quantity in the main `COSMETICS` table in the database
	    
		
		if(quantity == 0) {
			throw new ZeroQuantityException();
		}
		if(quantity < 0) {
			throw new NegativeQuantityException();
		}
		
		
	    PreparedStatement preparedStatement1=null;
    	try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/cart",
    					"root", 
    					password);
    			) {

			Class.forName("com.mysql.cj.jdbc.Driver");
			String query = "INSERT INTO CosmeticCart (CID, quantity) " +
                    "VALUES (?, ?) " +
                    "ON DUPLICATE KEY UPDATE quantity = quantity + ?";
			preparedStatement1=connection.prepareStatement(query);	
			preparedStatement1.setString(1, id);
			preparedStatement1.setInt(2, quantity);
			preparedStatement1.setInt(3, quantity);
			preparedStatement1.executeUpdate();
			
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
 
	    
	    
	    try (Connection connection = DriverManager.getConnection(
	            "jdbc:mysql://127.0.0.1:3306/products", "root", password)) {
 
	        // Update the Cosmetic's quantity in the database
	        String updateQuery = "UPDATE COSMETICS SET QUANTITY = QUANTITY - ? WHERE CID = ?";
	        PreparedStatement preparedStatement = connection.prepareStatement(updateQuery);
	        preparedStatement.setInt(1, quantity);
	        preparedStatement.setString(2, id);
	        int rowsAffected = preparedStatement.executeUpdate();
 
	        if (rowsAffected > 0) {
	            System.out.println("Cosmetic added to cart and database updated.");
	        } else {
	            System.out.println("Failed to update cosmetic quantity in database.");
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	
	
	
	@Override
	public TemporaryBookCart getBookCart() {
		TemporaryBookCart bookCart=new TemporaryBookCart();
		PreparedStatement preparedStatement=null;
    	try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/cart",
    					"root", 
    					password);
    			) {

			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("SELECT * FROM BookCart");	
			ResultSet resultSet= preparedStatement.executeQuery();
			
			while(resultSet.next()) {
				String id=resultSet.getString("BID");
				int quantity=resultSet.getInt("QUANTITY");
				bookCart.addItem(id,quantity);
			}
			return bookCart;
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public TemporaryCDCart getCDCart() {
		TemporaryCDCart cdCart=new TemporaryCDCart();
		PreparedStatement preparedStatement=null;
    	try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/cart",
    					"root", 
    					password);
    			) {

			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("SELECT * FROM CDCart");	
			ResultSet resultSet= preparedStatement.executeQuery();
			
			while(resultSet.next()) {
				String id=resultSet.getString("CDID");
				int quantity=resultSet.getInt("QUANTITY");
				cdCart.addItem(id,quantity);
			}
			return cdCart;
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public TemporaryCosmeticCart getCosmeticCart() {
		TemporaryCosmeticCart cosmeticCart=new TemporaryCosmeticCart();
		PreparedStatement preparedStatement=null;
    	try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/cart",
    					"root", 
    					password);
    			) {

			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("SELECT * FROM CosmeticCart");	
			ResultSet resultSet= preparedStatement.executeQuery();
			while(resultSet.next()) {
				String id=resultSet.getString("CID");
				int quantity=resultSet.getInt("QUANTITY");
				cosmeticCart.addItem(id,quantity);
			}
			return cosmeticCart;
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public void updateTransaction(double tax, double totalAmount) {
		PreparedStatement preparedStatement=null;
    	try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/transactions",
    					"root", 
    					password);
    			) {

			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("INSERT INTO TRANSACTION_CART(TAXAMOUNT, TOTALAMOUNT) VALUES(?,?)");	
			preparedStatement.setDouble(1, tax);
			preparedStatement.setDouble(2, totalAmount);
			preparedStatement.executeUpdate();
			
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
	
	@Override
	public ArrayList<Transaction> getTransactions() {
		ArrayList<Transaction> transactions= new ArrayList<Transaction>();
		PreparedStatement preparedStatement=null;
    	try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/transactions",
    					"root", 
    					password);
    			) {

			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("SELECT * FROM TRANSACTION_CART");	
			ResultSet resultSet= preparedStatement.executeQuery();
			while(resultSet.next()) {
				String id=resultSet.getString("TID");
				double tax=resultSet.getDouble("TAXAMOUNT");
				double totalAmount=resultSet.getDouble("TOTALAMOUNT");
				transactions.add(new Transaction(id,tax,totalAmount));
			}
			return transactions;
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}
	
	@Override
	public void updateTransactionDetail(int id, String pid, Time time, Date date, int quantity) {
		
		PreparedStatement preparedStatement=null;
    	try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/transactions",
    					"root", 
    					password);
    			) {

			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("INSERT INTO TRANSACTION_DETAILS(Tid, pid, Ttime, Tdate, quantity) VALUES(?,?,?,?,?)");	
			preparedStatement.setInt(1, id);
			preparedStatement.setString(2,pid);
			preparedStatement.setTime(2,time);
			preparedStatement.setDate(2,date);
			preparedStatement.setInt(2,quantity);
			preparedStatement.executeUpdate();
			
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public ArrayList<TransactionDetail> getTransactionDetails() {
		ArrayList<TransactionDetail> transactionDetails= new ArrayList<TransactionDetail>();
		PreparedStatement preparedStatement=null;
    	try(
    			Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/transactions",
    					"root", 
    					password);
    			) {

			Class.forName("com.mysql.cj.jdbc.Driver");
			preparedStatement=connection.prepareStatement("SELECT * FROM TRANSACTION_DETAILS");	
			ResultSet resultSet= preparedStatement.executeQuery();
			while(resultSet.next()) {
				int id=resultSet.getInt("TID");
				String pid=resultSet.getString("PID");
				Time time= resultSet.getTime("TTIME");
				Date date= resultSet.getDate("TDATE");
				int quantity =resultSet.getInt("QUANTITY");
				transactionDetails.add(new TransactionDetail(id,pid,time,date,quantity));
			}
			return transactionDetails;
    	} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	/*
	public ArrayList<BillFields> generateBill(TemporaryBookCart temporaryBookCart, TemporaryCDCart temporaryCDCart,
			TemporaryCosmeticCart temporaryCosmeticCart) {
		// TODO Auto-generated method stub
		Map<String, Integer> booksCart = temporaryBookCart.getItems();
		Map<String, Integer> cdsCart = temporaryCDCart.getItems();
		Map<String, Integer> cosmeticsCart = temporaryCosmeticCart.getItems();
		ArrayList<BillFields> bill = new ArrayList<>();
		for(String bId : booksCart.keySet()) {
			Book tempBook = getBookById(bId);
			BillFields book = new BillFields();
			book.setbId(bId);
			book.setbName(tempBook.getName());
			book.setbUnitPrice(tempBook.getPrice());
			book.setbQuantity(booksCart.get(bId));
			book.setbTotalPrice(tempBook.getPrice()*booksCart.get(bId));
			book.setbTax(0);
			book.setbNetAmt(book.getbTotalPrice());
			bill.add(book);
		}
		for(String cdId : cdsCart.keySet()) {
			CD tempCD = getCDById(cdId);
			BillFields cd = new BillFields();
			cd.setCdId(cdId);
			cd.setCdName(tempCD.getName());
			cd.setCdUnitPrice(tempCD.getPrice());
			cd.setCdQuantity(cdsCart.get(cdId));
			cd.setCdTotalPrice(tempCD.getPrice()*cdsCart.get(cdId));
			cd.setCdTax(cd.getCdTotalPrice()*0.1);
			cd.setCdNetAmt(cd.getCdTax()+cd.getCdTotalPrice());
			bill.add(cd);
		}
		for(String cId : cosmeticsCart.keySet()) {
			Cosmetic tempC = getCosmeticById(cId);
			BillFields c = new BillFields();
			c.setcId(cId);
			c.setcName(tempC.getName());
			c.setcUnitPrice(tempC.getPrice());
			c.setcQuantity(cosmeticsCart.get(cId));
			c.setcTotalPrice(tempC.getPrice()*cosmeticsCart.get(cId));
			c.setcTax(c.getcTotalPrice()*0.1);
			c.setcNetAmt(c.getcTax()+c.getcTotalPrice());
			bill.add(c);
		}
		return bill;
	}
	*/
	@Override
	public void emptyCart() {
		try(	
				Connection connection=
    			DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/cart",
    					"root", 
    					password);)
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			PreparedStatement preparedStatement1=connection.prepareStatement("TRUNCATE TABLE bookcart");
			preparedStatement1.executeUpdate();
			
			PreparedStatement preparedStatement2=connection.prepareStatement("TRUNCATE TABLE cdcart");
			preparedStatement2.executeUpdate();
			
			PreparedStatement preparedStatement3=connection.prepareStatement("TRUNCATE TABLE cosmeticcart");
			preparedStatement3.executeUpdate();

			
		}catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	

}
