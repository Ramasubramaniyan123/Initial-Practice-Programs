
package com.Exceptions.accessmodifiers.test;


import com.Exceptions.accessmodifiers.AMChild;
import com.Exceptions.accessmodifiers.AMShow;
import com.Exceptions.accessmodifiers.AccessModifier;
import com.Exceptions.accessmodifiers.defaultdemo.AMChildDiffPack;
import com.Exceptions.accessmodifiers.defaultdemo.AMShowDiffPack;

public class AccessModifierTest {
	public AccessModifierTest() {
		super();
	}
	public static void main(String[] args) {
System.out.println("Try programiz.pro");
        
        AccessModifier am = new AccessModifier();
        //private method cannot be accessed outside the class.
        //am.private_method();
        
        //Default method cannot be accessed in a different the package.
        //am.default_method();
        
        //Protected method cannot be accessed outside the subclass in a different package.
        //am.protected_method();
        
        //Public method is always accessible.
        am.public_method();
        
        //access all method through test_method.
        am.test_method();
        
        System.out.println("============");
        AMChild amc = new AMChild();
        
        //private method is not inherited.
        // amc.private_method();
        
        //Default method cannot be accessed in a different the package.
        //amc.default_method();
        
        //Protected method cannot be accessed outside the subclass in a different package.
        //amc.protected_method();
        
        //Public methods are inherited and accessible through subclasses.
        amc.public_method();
        
        //access all method through test_method.
        amc.test_method();
        
       System.out.println("============"); 

       AMShow ams = new AMShow();
       ams.testMethod();
       
       System.out.println("============"); 
       
       AMChildDiffPack amcdp = new AMChildDiffPack();
       
       //Private and Default methods aren't inherited outside the package hence unavailable.
       
       //Protected method is inherited but not visible outside the class.
       //amcdp.protected_method();
       
       //access protected and public methods of parent through test method.
       amcdp.test_method1();
       
       
       //public method of parent is inherited by child and accessible.
       amcdp.public_method();
       
       System.out.println("============"); 
       AMShowDiffPack amsdp = new AMShowDiffPack();
       
       //Private, Default and Protected methods of a class aren't visible outside the package.
       amsdp.testMethod();
       
	}

}
