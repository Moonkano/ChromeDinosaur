package src;

public class Bird extends Block  {

        Bird(int x, int y, int width, int height, Image img) {
            super(x, y, width, height, img);
        }

        public void move() {
            this.setX(getX() + velocityX); 

            if(Block.collision(dinosaur, this)) {
                gameOver = true;
                dinosaur.setImg(dinosaurDeadImg);
            }
        }
    }