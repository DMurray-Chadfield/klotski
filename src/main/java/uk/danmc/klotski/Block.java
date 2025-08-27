package uk.danmc.klotski;

import lombok.Getter;
import lombok.Setter;

import java.awt.*;

public class Block extends GridArea {
    @Getter
    @Setter
    private Color color;
}
