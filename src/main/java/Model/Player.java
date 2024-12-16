package Model;

import Controller.PlayerController;

import java.io.IOException;
import java.util.List;

public class Player {
    private final String name;
    public int position_index;


    private List<Property> Properties;

    private boolean bankrupt = false;
    private boolean jail = false;

    public Player(String name) {
        this.name = name;
    }



    public void rollDice() throws IOException {
        PlayerController.rollDice(this);
    }

    public void buyProperty() {
        PlayerController.buyProperty(this, position_index);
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

    public int getPosition_index() {
        return position_index;
    }

    public void setPosition_index(int position) {
        this.position_index = position;
    }
}