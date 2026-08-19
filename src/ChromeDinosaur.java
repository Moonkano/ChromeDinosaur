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


    // dinosaur
    int dinosaurWidth = 88;
    int dinosaurHeight = 94;
    int dinosaurX = 50;
    int dinosaurY = boardHeight - dinosaurHeight;

    Dinosaur dinosaur;

    //cactus
    int cactus1Width = 34;
    int cactus2Width = 69;
    int cactus3Width = 102;

    int cactusHeight = 70;
    int cactusX = 700;
    int cactusY = boardHeight - cactusHeight;
    ArrayList<Cactus> cactusArray;

    //bird
    int birdWidth = 45;
    int birdHeight = 60;
    int birdX = 700;
    int birdY =  birdHeight;
    ArrayList<Bird> birdArray;

    //physics
    int velocityX = -12; //cactus moving speed

    boolean gameOver = false;
    static int score = 0;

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
        dinosaur = new Dinosaur (dinosaurX, dinosaurY, dinosaurWidth, dinosaurHeight, dinosaurImg, dinosaurY, false, dinosaurImg, dinosaurDeadImg, dinosaurJumpImg, dinoDuckImg, dinosaurHeight);

        //cactus
        cactusArray = new ArrayList<Cactus>();

        //bird
        birdArray = new ArrayList<Bird>();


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
            Block cactus = new Cactus(cactusX, cactusY, cactus3Width, cactusHeight, cactus3Img);
            cactusArray.add((Cactus) cactus);
        }
        else if (placeCactusChance > .70) { // 20% chance you get cactus 2
            Block cactus = new Cactus(cactusX, cactusY, cactus2Width, cactusHeight, cactus2Img);
            cactusArray.add((Cactus) cactus);
        }
        else if (placeCactusChance > .50) {
            Block cactus = new Cactus (cactusX, cactusY, cactus1Width, cactusHeight, cactus1Img);
            cactusArray.add((Cactus) cactus); // 20% you get cactus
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
            Block bird = new Bird(birdX, birdY, birdWidth, birdHeight, birdImg);
            birdArray.add((Bird)bird);
        }
        else if(placeBirdChance > .70) {
            Block bird = new Bird(birdX, dinosaurY-15, birdWidth, birdHeight, birdImg);
            birdArray.add((Bird)bird);
        }
        else if(placeBirdChance > .50) {
            Block bird = new Bird(birdX, boardHeight-birdHeight, birdWidth, birdHeight, birdImg);
            birdArray.add((Bird) bird);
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
        g.drawImage(dinosaur.getImg(), dinosaur.getX(), dinosaur.getY(), dinosaur.getWidth(), dinosaur.getHeight(), null);
        //cactus
        for(int i = 0; i<cactusArray.size();i++){
            Block cactus = cactusArray.get(i);
            g.drawImage(cactus.getImg(), cactus.getX(), cactus.getY(), cactus.getWidth(), cactus.getHeight(), null);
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
            g.drawImage(bird.getImg(), bird.getX(), bird.getY(), bird.getWidth(), bird.getHeight(), null);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        dinosaur.move();
        score++;

        for(Cactus cactus: cactusArray) {
            cactus.move();

            if(Block.collision(dinosaur, cactus)) {
                gameOver = true;
                dinosaur.setImg(dinosaurDeadImg);
            }
        }

        for(Bird bird: birdArray){
            bird.move();

            if(Block.collision(dinosaur, bird)) {
                gameOver = true;
                dinosaur.setImg(dinosaurDeadImg);
            }
        }
        
        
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
            if(dinosaur.getY() == dinosaurY) {
                dinosaur.jump();
            }
            if (gameOver) {
                //restart game by resetting conditions
                dinosaur.stopDucking();
                dinosaur.setY(dinosaurY);
                dinosaur.velocityY = 0;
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
            dinosaur.duck();
        }

    }

    @Override
    public void keyReleased(KeyEvent e) { 
        if(e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_KP_DOWN) {
            dinosaur.stopDucking();
        }
    }
}
