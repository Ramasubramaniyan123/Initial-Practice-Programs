package ORG.Xcelevate.Restaurant.Pizza;

public abstract class Pizza {
	private String dough;
	private String size;
	private String thickness;
	private String[] toppings;
	protected boolean hasCheese;
	protected abstract void cook();
	protected Pizza(String dough,String size,String thickness, String [] toppings)
	{
	this.dough=dough;
	this.size=size;
	this.thickness=thickness;
	this.toppings=toppings;
	};
	protected Pizza(String dough,String size,String thickness, String [] toppings,boolean hasCheese)
	{
	this.dough=dough;
	this.size=size;
	this.thickness=thickness;
	this.toppings=toppings;
	this.hasCheese=hasCheese;
	};

}
