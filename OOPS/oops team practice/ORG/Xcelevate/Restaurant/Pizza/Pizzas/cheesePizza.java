package ORG.Xcelevate.Restaurant.Pizza.Pizzas;

import ORG.Xcelevate.Restaurant.Pizza.Pizza;

public class cheesePizza extends Pizza {
	public cheesePizza(String dough,String size,String thickness, String toppings){
		super(dough,size,thickness,toppings);
		super.hasCheese=true;
	}
    public void cook() {
        System. out.println("Cheese pizza is cooking");
    }
}
