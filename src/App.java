import javax.swing.*;
public class App {
    public static void main(String[] args) throws Exception {
        int boardWidth = 750;
        int boardHeight = 250;

        JFrame frame = new JFrame("Chrome Dinosaur");
        frame.setVisible(true); //makes frame visible
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null); // places window at center of screen
        frame.setResizable(false); // cant be resized
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // x button makes program close/end
    
        // now we want a jpanel
        // this lets us draw and render graphics
        // we'll use a new class for that

        ChromeDinosaur chromeDinosaur = new ChromeDinosaur();
        frame.add(chromeDinosaur); // adds to window
        frame.pack();
        chromeDinosaur.requestFocus();
        frame.setVisible(true);
    }
}
