import java.awt.*;
import javax.swing.*;
import java.util.Random;
import java.awt.event.*;
import javax.swing.JPanel;


public class Gamepanel extends JPanel implements ActionListener{
    //Screen
    static final int SCREEN_WIDTH = 700;
    static final int SCREEN_HEIGHT = 700;
    static final int UNIT_SIZE = 25;
    static final int GAME_UNIT = (SCREEN_WIDTH * SCREEN_HEIGHT)/ UNIT_SIZE;
    static final int DELAY = 75;
    final int x[] = new int[GAME_UNIT];
    final int y[] = new int[GAME_UNIT];

    int bodyParts= 6;  // How long our snake should be.
    int appleEaten;
    int applex; // Where the apple be in x-cordinate.
    int appley; // Where the apple be in y-cordinate.

    char direction = 'R';
    boolean running = false;
    Timer timer;
    Random random;

    
    Gamepanel(){

    }
    public void startGame(){

    }
    public void paintComponent(Graphics g){

    }
    public void draw(Graphics g){

    }
    public void move(){

    }
    public void checkApple(){

    }
    public void checkCollision(){

    }
    public void gameOver(Graphics g){

    }
    @Override
    public void actionPerformed(ActionEvent e) {
          
    }
    public class MyKeyAdapter extends KeyAdapter{
        @Override
        public void keyPressed(KeyEvent e){

        }
    }

}
