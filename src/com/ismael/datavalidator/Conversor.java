package com.ismael.datavalidator;

import java.util.InputMismatchException;

public class Conversor {

	static Integer stringToInteger(String number) throws NumberFormatException{
		for(int i = 0; i < number.length(); i++) {
			char c = number.charAt(i);
			
			if (!Character.isDigit(c) && c != '.') {
				throw new NumberFormatException("Non-numeric character detected.");
			}
		}
		
		Integer finalValue = Integer.parseInt(number);
		
		return finalValue;
	}
	
	static Double stringToDouble(String number) {
		for(int i = 0; i < number.length(); i++) {
			if(!Character.isDigit(number.charAt(i))) {
				throw new NumberFormatException("Non-numeric character detected.");
			}
		}
		
		Double finalValue = Double.parseDouble(number);
		
		return finalValue;
	}
	
	static boolean validateCpf(String cpfNumber) throws IllegalArgumentException, InputMismatchException, NumberFormatException {
		if(cpfNumber.length() != 14) {
			throw new IllegalArgumentException("Invalid length: CPF must have exactly 14 characters (000.000.000-00).");
		}
		if(cpfNumber.charAt(3) != '.' || cpfNumber.charAt(7) != '.' || cpfNumber.charAt(11) != '-') {
			throw new InputMismatchException("Invalid format: Expected XXX.XXX.XXX-XX.");
		}
		
		String numbersOnly = cpfNumber.replace(".", "").replace("-", "");
		for(int i = 0; i < numbersOnly.length(); i++) {
			if(!Character.isDigit(numbersOnly.charAt(i))) {
				throw new NumberFormatException("Invalid characters: The numeric fields must contain digits only.");
			}
		}
	
		return true;
	}
	
	static boolean validateEmail(String email) throws IllegalArgumentException, InputMismatchException{
		if(!email.contains("@")) {
			throw new IllegalArgumentException("Invalid email: Must contain '@' symbol.");
		}
		
		int posAt = email.indexOf('@');
		int posDot = email.lastIndexOf('.');
		
		if(posAt <= 0) {
			throw new IllegalArgumentException("Invalid prefix: Email must contain text before the '@' symbol.");
		}
		if(posDot <= posAt) {
			throw new InputMismatchException("Invalid domain: The domain separator dot must come after the '@' symbol.");
		}
		if(posDot - posAt <= 1) {
			throw new InputMismatchException("Invalid provider: There must be a domain name between '@' and the dot.");
		}
		if(posDot == (email.length() - 1)) {
			throw new InputMismatchException("Incomplete extension: Email cannot end with a dot.");
		}
		
		return true;
	}
	
	static String detectType(String string) {
		try {
			stringToInteger(string);
			return "INTEGER";
		}
		catch (Exception e) { }
		try {
			stringToDouble(string);
			return "DOUBLE";
		}
		catch (Exception e) { }
		try {
			validateCpf(string);
			return "CPF";
		}
		catch (Exception e) { }
		try {
			validateEmail(string);
			return "EMAIL";
		}
		catch (Exception e) { }
		
		return "TEXTO";
	}
	
}
