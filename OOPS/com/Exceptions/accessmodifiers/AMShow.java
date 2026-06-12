package com.Exceptions.accessmodifiers;
public class AMShow {
	public AMShow() {
		super();
	}
	
	public void testMethod() {
		AccessModifier am = new AccessModifier();
		
		//Private methods aren't visible outside the class.
		//am.private_method();
		
		//Default methods are visible within the package.
		am.default_method();
		
		//Protected methods are visible within the package.
		am.protected_method();
		
		//Public method.
		am.public_method();
	}

}
