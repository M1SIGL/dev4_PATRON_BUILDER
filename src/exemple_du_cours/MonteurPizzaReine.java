package exemple_du_cours;

public class MonteurPizzaReine extends MonteurPizza {

    public void monterPate() {
        pizza.setPate("croisée");
    }

    public void monterSauce() {
        pizza.setSauce("douce");
    }

    public void monterGarniture() {
        pizza.setGarniture("jambon+champignon");
    }
}
