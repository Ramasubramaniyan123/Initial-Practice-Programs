/**
 * 
 */
package com.Exceptions.exceptionHandling;

/**
 * 
 */
public class BankException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	public BankException() {
		super();
	}

	/**
	 * @param message
	 */
	public BankException(String message) {
		super(message);
	}

	/**
	 * @param cause
	 */
	public BankException(Throwable cause) {
		super(cause);
	}

	/**
	 * @param message
	 * @param cause
	 */
	public BankException(String message, Throwable cause) {
		super(message, cause);
	}

}
