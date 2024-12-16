package View;

import Model.Position;
import com.googlecode.lanterna.TextColor;

import java.io.IOException;
import java.util.List;

public class PawnView {
    protected TextColor.RGB color;
    private final Display display;

    public PawnView(Display display) {
        this.display = display;
    }

    void removePawn(int getPositionsPawn, int getPositionsPawnY) {
        List<List<String>> emptyMatrix;
    }

    public void draw(Position position) throws IOException {
        List<String> drawingMatrix = List.of(" O ", "/|\\", "/\\");

        for (int i=0; i<drawingMatrix.size(); i++){
            display.showMessage(drawingMatrix.get(i), position.getX(), position.getY()-1);
        }


    }
}
