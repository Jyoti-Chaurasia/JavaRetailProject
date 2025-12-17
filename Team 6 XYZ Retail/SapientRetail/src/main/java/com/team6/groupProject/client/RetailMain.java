package com.team6.groupProject.client;

import java.util.Scanner;

import com.team6.groupProject.presentation.RetailPresentation;
import com.team6.groupProject.presentation.RetailPresentationImpl;
import com.team6.groupProject.services.RetailServices;
import com.team6.groupProject.services.RetailServicesImpl;

public class RetailMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RetailPresentation retailPresentation  = new RetailPresentationImpl();
		Scanner scanner = new Scanner(System.in);
        while(true) {
        	retailPresentation.showMenu();
        	System.out.println("Enter Choice : ");
        	retailPresentation.performMenu(scanner.nextInt());
        }
        
	}
	
}
