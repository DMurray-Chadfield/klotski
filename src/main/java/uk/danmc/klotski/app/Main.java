package uk.danmc.klotski.app;

import uk.danmc.klotski.Grid;
import uk.danmc.klotski.RectangularGridArea;

public class Main {
    public static void main(String[] args) {
        Grid board = new Grid(
                new RectangularGridArea(3, 4)
        );

        board.draw();
    }
}
