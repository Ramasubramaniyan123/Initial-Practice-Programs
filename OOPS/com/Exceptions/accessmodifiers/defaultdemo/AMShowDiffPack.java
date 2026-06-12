
package com.Exceptions.accessmodifiers.defaultdemo;

import com.Exceptions.accessmodifiers.AccessModifier;
public class AMShowDiffPack {

	public AMShowDiffPack() {
		super();
	}
	
	public void testMethod() {
		AccessModifier am = new AccessModifier();
		
		//Private methods aren't visible outside the class.
		//am.private_method();
		
		//Default methods are not visible outside the package.
		//am.default_method();
		
		//Protected methods are not visible outside the package.
		//am.protected_method();
		
		//Public method.
		am.public_method();
	}

}
