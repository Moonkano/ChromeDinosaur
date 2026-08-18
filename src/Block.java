import java.awt.*;

abstract class Block {
        private int x;
        private int y;
        private int width;
        private int height; 
        private Image img;

        Block(int x, int y, int width, int height, Image img){
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.img = img;
        }

        public abstract void move();


        static boolean collision(Block a, Block b) {
        return a.x < b.x + b.width &&
        a.x + a.width > b.x &&
        a.y < b.y + b.height &&
        a.y + a.height > b.y; 
        // intersection of two rectangles
    }

        public int getX() {
            return this.x;
        }
        public int getY() {
            return this.y;
        }
        public int getWidth() {
            return this.width;
        }
        public int getHeight() {
            return this.height;
        }
        public Image getImg() {
            return this.img;
        }

        public void setX(int x) {
            this.x = x;
        }
        public void setY(int y) {
            this.y = y;
        }
        public void setWidth(int width) {
            this.width = width;
        }
        public void setHeight(int height) {
            this.height = height;
        }
        public void setImg(Image img) {
            this.img = img;
        }
    }