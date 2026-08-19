import java.awt.*;
import java.awt.event.*; // these two are for jpanel
import java.util.ArrayList; // stores all characters in game.
import javax.swing.*;

  public class Dinosaur extends Block{
        static int gravity = 1;
        boolean ducking = false;

        Image dinosaurImg;
        Image dinosaurDeadImg;
        Image dinosaurJumpImg;
        Image dinoDuckImg;
        int velocityY = 0;
        int dinosaurY;
        int dinosaurHeight;

        Dinosaur(int x, int y, int width, int height, Image img, int dinosaurY, boolean ducking, Image dinosaurImg, Image dinosaurDeadImg, Image dinosaurJumpImg, Image dinoDuckImg, int dinosaurHeight) {
            super(x, y, width, height, img);
            this.ducking = ducking;
            this.dinosaurImg = dinosaurImg;
            this.dinosaurDeadImg = dinosaurDeadImg;
            this.dinosaurJumpImg = dinosaurJumpImg;
            this.dinoDuckImg = dinoDuckImg;
            this.dinosaurY = dinosaurY;
            this.dinosaurHeight= dinosaurHeight;
        }

        public void move(){
            velocityY += gravity;
            this.setY(this.getY() + velocityY);

            if(this.getY() > dinosaurY) { // stop the dinosaur from going through the ground
                if(ducking == true){
                    this.setY((dinosaurY + this.dinosaurHeight) - (this.dinosaurHeight) / 2); 
                }
                else if (ducking == false) {
                    this.setY(dinosaurY);
                    this.setImg(dinosaurImg);
                }
                velocityY = 0;
            }
        }

        public void jump() {
            velocityY = -17;
            this.setImg(dinosaurJumpImg);
        }

        public void duck() {
            if(this.getY() == dinosaurY){
                ducking = true;
                this.setImg(dinoDuckImg);
                this.setHeight(this.dinosaurHeight/2);
                this.setY((dinosaurY + this.dinosaurHeight) - (this.dinosaurHeight/2)); // floor - height
            }
        }
        public void stopDucking() {
            ducking = false;
            this.setImg(dinosaurImg);
            this.setHeight(dinosaurHeight);
            this.setY(dinosaurY);
        }
    }