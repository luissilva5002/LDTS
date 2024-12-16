package Controller;

import Model.Dice;
import Model.Pawn;
import View.DiceView;
import View.Display;

import java.io.IOException;

public class DiceController {
    static boolean doubles;
    private static final Dice dice = new Dice();
    private static DiceView view;
    static Pawn pawn;

    public DiceController(Display display, Pawn pawn) {
        this.view = new DiceView(display);
        this.pawn = pawn;
    }

    public static int rollDices() throws IOException {
        int finalDice1;
        int finalDice2;

        for (int i = 0; i < 20; i++) {
            try {
                int currentDice1 = dice.random.nextInt(6) + 1;
                int currentDice2 = dice.random.nextInt(6) + 1;
                view.displayRoll(currentDice1, currentDice2);
            } catch (Exception e) {
                System.err.println("An error occurred during dice roll: " + e.getMessage());
                e.printStackTrace();
            }
        }

        finalDice1 = dice.random.nextInt(6) + 1;
        finalDice2 = dice.random.nextInt(6) + 1;

        doubles = (finalDice1 == finalDice2);

        pawn.move();

        return finalDice1 + finalDice2;
    }
}

