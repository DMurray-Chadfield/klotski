package uk.danmc.klotski;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RectangularGridArea extends GridArea {
    private Integer xMin;
    private Integer xMax;

    private Integer yMin;
    private Integer yMax;

    public RectangularGridArea(Integer xMin, Integer xMax, Integer yMin, Integer yMax) {
        this.xMin = xMin;
        this.xMax = xMax;
        this.yMin = yMin;
        this.yMax = yMax;

        for (int x = xMin; x <= xMax; x++) {
            for (int y = yMin; y <= yMax; y++) {
                coords.add(new Coordinate(x, y));
            }
        }
    }

    public RectangularGridArea(Integer xMax, Integer yMax) {
        this(0, xMax, 0, yMax);
    }
}
