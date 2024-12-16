package Controller;

import Model.Pawn;
import Model.Player;
import Model.Position;
import View.Display;
import View.PawnView;

import java.io.IOException;

public class PawnController {
    private static final int cellWidth = 21;
    private static final int cellHeight = 10;
    private static int x=0;
    private static int y=0;
    private static Display display;
    static PawnView view = new PawnView(display);

    PawnController(Display display){
        this.display = display;
    }


    public static void move(int steps, Player player) throws IOException {
        int boardWidth = 5;
        int boardHeight = 5;

        int pos = player.getPosition_index();

        int totalCells = 2 * (boardWidth + boardHeight - 2);

        for (int i = 0; i < steps + pos; i++){
            //move right
            if (y == 0 && x < (boardWidth - 1) * cellWidth){
                x += cellWidth;
            }
            //move down
            else if (x == (boardWidth - 1) * cellWidth && y < (boardHeight - 1) * cellHeight){
                y += cellHeight;
            }
            //move left
            else if (y == (boardHeight - 1) * cellHeight && x > 0){
                x -= cellWidth;
            }
            //move up
            else if (x == 0 && y > 0) {
                y -= cellHeight;
            }
        }

        Position position = new Position(x, y);

        int newPos = (pos + steps) % totalCells;

        player.setPosition_index(newPos);

        view.draw(position);
    }
}
