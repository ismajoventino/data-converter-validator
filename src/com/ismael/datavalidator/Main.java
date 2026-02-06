package com.ismael.datavalidator;

import java.util.InputMismatchException;

public class Main {

	public static void main(String[] args) {
		
		String text1 = "123";
		String text2 = "500";
		String text3 = "helloo";
		String cpf = "123.456.789-00";
		String email = "ismajoventino@gmail.com";
		
		try {
			Integer intNumber = Conversor.stringToInteger(text1);
			System.out.println(intNumber);
		} 
		catch (NumberFormatException e) {
			System.out.println("ERROR: " + e.getMessage());
		}
		
		try {
			Double doubleNumber = Conversor.stringToDouble(text2);
			System.out.println(doubleNumber);
		}
		catch (NumberFormatException e) {
			System.out.println("ERROR: " + e.getMessage());
		}
		
		try {
			if(Conversor.validateCpf(cpf)) {
				System.out.println("CPF is valid!");
			}
		}
		catch (IllegalArgumentException | InputMismatchException e){
			System.out.println("ERROR: " + e.getMessage());
		}
		
		try {
			Conversor.validateEmail(email);
			System.out.println("Email is valid!");
		} 
		catch(IllegalArgumentException | InputMismatchException e) {
			System.out.println("ERROR: " + e.getMessage());
		}
			
		System.out.println(Conversor.detectType(cpf));
		System.out.println(Conversor.detectType(text1));
		System.out.println(Conversor.detectType(text2));
		System.out.println(Conversor.detectType(text3));
		System.out.println(Conversor.detectType(email));
		
		
	}

}
