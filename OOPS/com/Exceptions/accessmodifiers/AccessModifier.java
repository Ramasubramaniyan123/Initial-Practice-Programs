package com.Exceptions.accessmodifiers;

public class AccessModifier {
	
    private int var1;
    protected int var2;
    public int var3;
    
    private void private_method(){
        System.out.println("I am a private method.");
    }
    
    public void public_method(){
        System.out.println("I am a public method.");
    }
    
    protected void protected_method(){
       System.out.println("I am a protected method."); 
    }
    
    void default_method(){
       System.out.println("I am a default method."); 
    }
    
    public void test_method(){
        this.private_method();
        this.default_method();
        this.protected_method();
        this.public_method();
    }

}		
