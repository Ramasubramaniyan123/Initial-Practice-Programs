package ORG.Xcelevate.PizzaStore.Main;
import ORG.Xcelevate.PizzaStore.Dominos.Pizza;
public class MainPizza {
    public static void main(String[] args) {

        Pizza dPizza = new Pizza();
        ORG.Xcelevate.PizzaStore.PizzaHut.Pizza hPizza = new ORG.Xcelevate.PizzaStore.PizzaHut.Pizza();
        ORG.Xcelevate.PizzaStore.XcelevatePizza.Pizza xPizza = new ORG.Xcelevate.PizzaStore.XcelevatePizza.Pizza();

        dPizza.showMessage();
        hPizza.showMessage();
        xPizza.showMessage();
    }
}
