import java.awt.*;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.prefs.Preferences;


class BreakOut extends JPanel implements Runnable, KeyListener
{
    private boolean[] keys; // this stores booleans for when a key is pressed or not.
    //PROCESS EACH ONE OF THESE ONE AT A TIME
    private Brick background;  //this is only here to make sure the basics work
    private Paddle pad;    // this is the paddle that moves across the bottom of the screen
    private Ball r; // this is the ball that bounces around the screen
    private ArrayList< Brick > bricks; // this is the list of bricks that are to be drawn on the screen
    private Preferences prefs = Preferences.userRoot().node(this.getClass().getName());
    private boolean gameOver=false;
    private boolean gameStart=false;
    private boolean alive=false;
    private int paddleDirection = 1;
    public BreakOut() // create all instance in here
    {
//        setBackground(Color.WHITE);
        //make the keys array big enough to store all keys pressed
        keys = new boolean[5];    // scroll down to see the keyPressed method
        //Step 1
        //make a new Brick
        background = new Brick(0,0,800,800);
        r= new Ball(203,90,30,30,"red");
        //Step 2
        //make a new Paddle
        //initialize the Paddle, put the paddle close to the bottom of the screen
        //Step 3
        //make a new Ball
        //initialize the Ball
        //Step 4
        //make an ArrayList of Bricks
        //Step 5
        //make a for loop to add Bricks to your ArrayList< Brick >
        //        bricks.add( new Brick( x, y , w, h ) );
        //        each brick will need to have different x & y coordinates, but same width and height
        //    use Math.random
        //        the x & y coordinates should be based on the width and height you choose

        //DO NOT TOUCH these 3 lines
        //these lines load the listener that listens for the keyboard presses
        addKeyListener( this );    //
        setFocusable( true );     // Do NOT DELETE these three lines
        new Thread(this).start();
    }

    public void paint( Graphics window )// all other paint methods and game logic goes in here.
    {
        background.paint(window);
        r.paint(window);
    }
    // only edit if you would like to add more key functions
    public void keyPressed(KeyEvent e)
    {
        if( e.getKeyCode()  == KeyEvent.VK_UP )
        {
            keys[0]=true;
        }
        if( e.getKeyCode()  == KeyEvent.VK_LEFT )
        {
            keys[1]=true;
        }
        if( e.getKeyCode()  == KeyEvent.VK_RIGHT )
        {
            keys[2]=true;

        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            keys[3] = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            keys[4] = true;
        }
    }
    // do not edit anything from this point on!!!
    public void keyTyped(KeyEvent e)
    {
        keyPressed( e );
    }
    public void keyReleased(KeyEvent e)    {
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            keys[0] = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            keys[1] = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            keys[2] = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            keys[3] = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            keys[4] = false;
        }
    }
    public void run() {
        try {
            while (true) {
                Thread.sleep(10);
                repaint();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
