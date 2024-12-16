package Model;


import Controller.PawnController;

import java.io.IOException;

public class Pawn{
    Player player;
    int steps;

    Pawn(Player player, int steps){
        this.player = player;
        this.steps = steps;
    }

    public void move() throws IOException {
        PawnController.move(steps, player);
    }
}
