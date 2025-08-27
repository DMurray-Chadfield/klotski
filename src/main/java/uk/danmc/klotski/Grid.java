package uk.danmc.klotski;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Grid {
    private final RectangularGridArea area;

    public void draw() {

        char[][] chars = new char[area.getYMax() + 1][area.getXMax() + 1];

        for (Coordinate c : area.getCoords()) {
            if (c.getY() >= 0 && c.getY() < chars.length && c.getX() >= 0 && c.getX() < chars[0].length) {
                chars[c.getY()][c.getX()] = '.';
            }
        }


        System.out.println("Coordinate Grid:");
        for (char[] aChar : chars) {
            for (char c : aChar) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }
}
