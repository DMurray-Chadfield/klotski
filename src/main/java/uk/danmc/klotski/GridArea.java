package uk.danmc.klotski;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

public class GridArea {
    @Getter
    @Setter
    protected List<Coordinate> coords = new ArrayList<>();
}
