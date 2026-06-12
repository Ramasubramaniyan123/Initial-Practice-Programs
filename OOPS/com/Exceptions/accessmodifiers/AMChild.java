
package com.Exceptions.accessmodifiers;

/**
 * 
 */
public class AMChild extends AccessModifier{

	public void test_method1(){
        
		//Private method is not inherited and hence not accessible.
		//private_method();
		
		//Default method is inherited within the package.
        this.default_method();
        
        //Protected method is inherited within the package.
        this.protected_method();
        
        //Public method.
        this.public_method();
	}
}
