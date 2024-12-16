package Model;

import Controller.PlayerController;
import java.util.List;

public class Player {
    private final String name;
    public int position;


    private List<Property> Properties;

    private boolean bankrupt = false;
    private boolean jail = false;

    public Player(String name) {
        this.name = name;
    }



    public void rollDice() {
        PlayerController.rollDice(this);
    }

    public void buyProperty() {
        PlayerController.buyProperty(this, position);
    }



    public void buyHouse() {
        PlayerController.buyHouse(this);
    }

    public String buyHouseDescription(){
        if (jail) return "You cannot buy a house because you are in Jail";
        else return "Bought House";
    }

    public String buyPropertyDescription(){
        if (jail) return "You cannot buy a property because you are in Jail";
        else return "Bought Property";
    }

    public String getStateDescription(){
        return PlayerController.getStateDescription();
    }



    public String getName() {
        return this.name;
    }

    public boolean getState() {
        return this.jail;
    }

    public void setState(boolean jail) {
        this.jail = jail;
    }

    public boolean getBankrupt(){
        return this.bankrupt;
    }

    public void setBankrupt(boolean bankrupt){
        this.bankrupt = bankrupt;
    }
}