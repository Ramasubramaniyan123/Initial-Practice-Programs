/**
 * 
 */
package com.Exceptions.exceptionHandling.test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

import OOPS.com.Exceptions.exceptionHandling.BankException;

/**
 * 
 */
public class ExceptionTest {

	/**
	 * 
	 */
	public ExceptionTest() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) throws BankException {
		System.out.println("Hello World.");
		ExceptionTest et = new ExceptionTest();
		try {
			et.testMethod3();
		} catch (BankException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	public void testMethod1() throws BankException{
		
		System.out.println("Traditional approach.");
		
		FileReader reader = null;
		try {
			File f = new File("");
			reader = new FileReader(f);
		}catch(FileNotFoundException e) {
			System.out.println("Caught exception:" + e);
			e.printStackTrace();
			throw new BankException("Custom Message", e);
		}catch(NullPointerException e) {
			System.out.println("Caught exception:" + e);
			e.printStackTrace();
			throw new BankException("Custom Message", e);
		}
		finally {
			try {
				if(reader!= null) {
					reader.close();
				}
			} catch (IOException e) {
				System.out.println("Caught exception:" + e);
				e.printStackTrace();
				new BankException("Custom Message", e);
			}
		}
	}
	
	public void testMethod2() throws BankException{
		System.out.println("Try with multicatch approach.");
		
		try {
			File f = new File("");
			FileReader reader = new FileReader(f);
		}catch(NullPointerException | IOException e) {
			System.out.println("Caught exception:" + e);
			e.printStackTrace();
			throw new BankException("Custom Message", e);
		}
	}
	
	public void testMethod3() throws BankException{
	
		try (
				FileReader reader = new FileReader(new File(""));
			){ 

			} catch(NullPointerException | IOException e) {
				System.out.println("Caught exception:" + e);
//				e.printStackTrace();
				throw new BankException("Custom Message", e);
			}
	}
}
