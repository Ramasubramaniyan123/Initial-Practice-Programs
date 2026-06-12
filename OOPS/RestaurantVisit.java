class Restaurant {
	String name;
	String location;
	String staffBehaviour;
	boolean isAC;
	Restaurant(){
		name="Nellai restaurant";
		location="City Main Road";
		staffBehaviour="Courteous";
		isAC=true;
	}
	void showRestaurantDetails(){
		System.out.println("Restaurant Name: "+name);
		System.out.println("Location: "+ location);
		System.out.println("AC Facility: "+ isAC);
		System.out.println("Staff Behaviour: "+staffBehaviour);
	}
}
class FoodDetails extends Restaurant{
	String varietyOfFood;
	String foodQuality;
	String specialDish;
	boolean isSeaFoodFresh;
	FoodDetails(){
		varietyOfFood="Punjabi, South Indian, Chinese and others";
		foodQuality = "Awesome";
		specialDish = "Kashmiri Rogan Josh";
		isSeaFoodFresh=true;
	}
	void showFoodDetails(){
		System.out.println("Varieties of Food: "+varietyOfFood);
		System.out.println("Food Quality: "+foodQuality);
		System.out.println("Special Dish: "+specialDish);
		System.out.println("Sea Food Fresh: "+isSeaFoodFresh);
	}
}
class Customer extends FoodDetails{
	String occasion;
	String familyReaction;
	Boolean planToVisitAgain;
	Customer(){
		occasion = "Diwali";
		familyReaction="Loved it and decided to visit for Christmas";
		planToVisitAgain=true;
	}
	void showCustomerExperience(){
		System.out.println("Occasion: "+occasion);
		System.out.println("Family reaction: "+familyReaction);
		System.out.println("Plan to visit again: "+planToVisitAgain);
	}
}
class LoyalityMembership extends Customer{
	boolean isMember;
	double discountPercent;
	double totalBill;
	double finalBill;
	LoyalityMembership(){
		isMember=true;
		discountPercent=20.0;
		totalBill=2500.0;
		if(isMember){
			finalBill=totalBill-(totalBill*discountPercent / 100);
		}else{
			finalBill=totalBill;
		}
	
	}
	void showMembershipDetails(){
		System.out.println("Loyality Member: "+isMember);
		if (isMember) {
            	System.out.println("Discount Percentage: " + discountPercent + "%");
            	System.out.println("Original Bill: " + totalBill);
            	System.out.println("Final Bill After Discount: " + finalBill);
            	System.out.println("Membership Benefits: Free birthday dessert, 10% cashback, priority table booking.");
        } else {
            System.out.println("No Membership Benefits Applied.");
       	 }
	}
}
public class RestaurantVisit{
	public static void main(String[]args){
		LoyalityMembership v=new LoyalityMembership();
		System.out.println("Restaurant Details");
		v.showRestaurantDetails();
		System.out.println("\nFood Details");
        	v.showFoodDetails();
		System.out.println("\nVisit Experience");
        	v.showCustomerExperience();
		System.out.println("\nLoyalty Membership Details");
        	v.showMembershipDetails();
	}
}

















