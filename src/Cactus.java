import java.awt.*;
import java.awt.event.*; // these two are for jpanel
import java.util.ArrayList; // stores all characters in game.
import javax.swing.*;

public class Cactus extends Block{
        int velocityX =-12;
         Cactus (int x, int y, int width, int height, Image img) {
            super(x, y, width, height, img);
        }

        public void move() {
            this.setX(getX() + velocityX); 
        }
}
