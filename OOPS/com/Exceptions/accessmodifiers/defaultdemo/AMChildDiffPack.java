package com.Exceptions.accessmodifiers.defaultdemo;

import com.Exceptions.accessmodifiers.AccessModifier;
public class AMChildDiffPack extends AccessModifier{
	public void test_method1(){
        
		//Private method is not inherited and hence not accessible.
		//private_method();
		
		//Default method is not inherited outside the package.
        //this.default_method();
        
        //Protected method is inherited outside the package.
        this.protected_method();
        
        //Public method.
        this.public_method();
	}
}
