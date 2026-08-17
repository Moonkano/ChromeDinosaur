import java.awt.*;
import java.awt.event.*; // these two are for jpanel
import java.util.ArrayList; // stores all characters in game.
import javax.swing.*;

public class ChromeDinosaur extends JPanel implements ActionListener, KeyListener{
    int boardWidth = 750;
    int boardHeight = 250;

    // images
    Image dinosaurImg;
    Image dinosaurDeadImg;
    Image dinosaurJumpImg;
    Image cactus1Img;
    Image cactus2Img;
    Image cactus3Img;

    Image birdImg;
    Image dinoDuckImg;

    class Block {
        int x;
        int y;
        int width;
        int height; 
        Image img;

        Block(int x, int y, int width, int height, Image img){
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.img = img;
        }
    }

    // dinosaur
    int dinosaurWidth = 88;
    int dinosaurHeight = 94;
    int dinosaurX = 50;
    int dinosaurY = boardHeight - dinosaurHeight;

    Block dinosaur;

    //cactus
    int cactus1Width = 34;
    int cactus2Width = 69;
    int cactus3Width = 102;

    int cactusHeight = 70;
    int cactusX = 700;
    int cactusY = boardHeight - cactusHeight;
    ArrayList<Block> cactusArray;

    //bird
    int birdWidth = 45;
    int birdHeight = 60;
    int birdX = 700;
    int birdY =  birdHeight;
    ArrayList<Block> birdArray;

    //physics
    int velocityX = -12; //cactus moving speed
    int velocityY = 0; // dinosaur jump speed
    int gravity = 1;

    boolean gameOver = false;
    boolean ducking = false;
    int score = 0;


    Timer gameLoop;
    Timer placeCactusTimer;
    Timer placeBirdTimer;

    public ChromeDinosaur() {
        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.lightGray);
        setFocusable(true);
        addKeyListener(this);

        // create image icon
        //pass in location of the image
        // want image itself which is why we use image method
        dinosaurImg = new ImageIcon(getClass().getResource("./img/dino-run.gif")).getImage();
        dinosaurDeadImg = new ImageIcon(getClass().getResource("./img/dino-dead.png")).getImage();
        dinosaurJumpImg = new ImageIcon(getClass().getResource("./img/dino-jump.png")).getImage();
        cactus1Img = new ImageIcon(getClass().getResource("./img/cactus1.png")).getImage();
        cactus2Img = new ImageIcon(getClass().getResource("./img/cactus2.png")).getImage();
        cactus3Img = new ImageIcon(getClass().getResource("./img/cactus3.png")).getImage();
        birdImg = new ImageIcon(getClass().getResource("./img/bird.gif")).getImage();
        dinoDuckImg = new ImageIcon(getClass().getResource("./img/dino-duck.gif")).getImage();

        //dinosaur
        dinosaur = new Block (dinosaurX, dinosaurY, dinosaurWidth, dinosaurHeight, dinosaurImg);

        //cactus
        cactusArray = new ArrayList<Block>();

        //bird
        birdArray = new ArrayList<Block>();


        //game timer
        gameLoop = new Timer(1000/60, this); // 1000/6- = 60 frames per 1000ms (1s), update
        gameLoop.start();

        //place cactus timer
        placeCactusTimer = new Timer(1500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placeCactus();
            }
        });
        placeCactusTimer.start();

        // bird timer
        placeBirdTimer = new Timer(2300, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placeBird();
            }
        });
        placeBirdTimer.start();
    }

    void placeCactus() {
        if(gameOver) {
            return;
        }

        double placeCactusChance = Math.random(); // 0 - 0.99999
        if (placeCactusChance > .90) { // 10% chance
            Block cactus = new Block(cactusX, cactusY, cactus3Width, cactusHeight, cactus3Img);
            cactusArray.add(cactus);
        }
        else if (placeCactusChance > .70) { // 20% chance you get cactus 2
            Block cactus = new Block(cactusX, cactusY, cactus2Width, cactusHeight, cactus2Img);
            cactusArray.add(cactus);
        }
        else if (placeCactusChance > .50) {
            Block cactus = new Block (cactusX, cactusY, cactus1Width, cactusHeight, cactus1Img);
            cactusArray.add(cactus); // 20% you get cactus
        }

        if(cactusArray.size() > 10) {
            cactusArray.remove(0); // remove first cactus from array list
        }
    }

    void placeBird() {
        if(gameOver) {
            return;
        }

        double placeBirdChance = Math.random(); 
        if (placeBirdChance > .90) {
            Block bird = new Block(birdX, birdY, birdWidth, birdHeight, birdImg);
            birdArray.add(bird);
        }
        else if(placeBirdChance > .70) {
            Block bird = new Block(birdX, dinosaurY-15, birdWidth, birdHeight, birdImg);
            birdArray.add(bird);
        }
        else if(placeBirdChance > .50) {
            Block bird = new Block(birdX, boardHeight-birdHeight, birdWidth, birdHeight, birdImg);
            birdArray.add(bird);
        }
        if(birdArray.size() > 10) {
            birdArray.remove(0);
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        //dinosaur
        g.drawImage(dinosaur.img, dinosaur.x, dinosaur.y, dinosaur.width, dinosaur.height, null);
        //cactus
        for(int i = 0; i<cactusArray.size();i++){
            Block cactus = cactusArray.get(i);
            g.drawImage(cactus.img, cactus.x, cactus.y, cactus.width, cactus.height, null);
        }

        //score
        g.setColor(Color.black);
        g.setFont(new Font("Courier", Font.PLAIN, 32));
        if(gameOver) {
            g.drawString("Game Over: " + String.valueOf(score), 10, 35);
        }
        else {
            g.drawString(String.valueOf(score), 10, 35);
        }

        //bird
        for(int i = 0; i<birdArray.size();i++) {
            Block bird = birdArray.get(i);
            g.drawImage(bird.img, bird.x, bird.y, bird.width, bird.height, null);
        }
    }

    public void move() {
        //dinosaur
        velocityY += gravity;
        dinosaur.y += velocityY;

        if(dinosaur.y > dinosaurY) { // stop the dinosaur from going through the ground
            if(ducking == true){
                dinosaur.y = (dinosaurY + dinosaurHeight) - (dinosaurHeight / 2); 
            }
            else if (ducking == false) {
                dinosaur.y = dinosaurY;
                dinosaur.img = dinosaurImg;
            }
            velocityY = 0;
        }

        //cactus
        for(int i = 0; i < cactusArray.size(); i++) {
            Block cactus = cactusArray.get(i);
            cactus.x += velocityX;

            if(collision(dinosaur, cactus)){
                gameOver = true;
                dinosaur.img = dinosaurDeadImg;
            }
        }

        //bird
        for(int i = 0; i < birdArray.size(); i++) {
            Block bird = birdArray.get(i);
            bird.x += velocityX;

            if(collision(dinosaur, bird)) {
                gameOver = true;
                dinosaur.img = dinosaurDeadImg;
            }
        }

        //score
        score++;
    }

    boolean collision(Block a, Block b) {
        return a.x < b.x + b.width &&
        a.x + a.width > b.x &&
        a.y < b.y + b.height &&
        a.y + a.height > b.y; 
        // intersection of two rectangles
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint(); // calls paint component!
        if(gameOver) {
            placeCactusTimer.stop();
            placeBirdTimer.stop();
            gameLoop.stop();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) { }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            //System.out.println("JUMP!");
            if(dinosaur.y == dinosaurY) {
                velocityY = -17;
                dinosaur.img = dinosaurJumpImg;
            }
            if (gameOver) {
                //restart game by resetting conditions
                dinosaur.y = dinosaurY;
                dinosaur.img = dinosaurImg;
                velocityY = 0;
                cactusArray.clear();
                birdArray.clear();
                score = 0;
                gameOver = false;
                gameLoop.start();
                placeBirdTimer.start();
                placeCactusTimer.start();
            }
        }

        if(e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_KP_DOWN) {
            if(dinosaur.y == dinosaurY){
                ducking = true;
                dinosaur.img = dinoDuckImg;
                dinosaur.height = dinosaurHeight/2;
                dinosaur.y = (dinosaurY + dinosaurHeight) - (dinosaurHeight/2); // floor - height
            }
        }

    }

    @Override
    public void keyReleased(KeyEvent e) { 
        if(e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_KP_DOWN) {
            ducking = false;
            dinosaur.img = dinosaurImg;
            dinosaur.height = dinosaurHeight;
            dinosaur.y = dinosaurY;
        }
    }
}
