import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener {
    static final int SCREEN_WIDTH = 600;
    static final int SCREEN_HEIGHT = 600;
    static final int UNIT_SIZE = 25;
    static final int GAME_UNITS = (SCREEN_WIDTH*SCREEN_HEIGHT) / UNIT_SIZE;
    static final int GAME_SPEED_MS = 75;
    static final int INITIAL_BODY_PARTS = 6;
    static final String GAME_FONT = "Monospaced";
    static final Color SNAKE_HEAD_COLOR = Color.green;
    static final Color SNAKE_BODY_COLOR = new Color(45, 180, 0);
    static final Color GRID_COLOR = new Color(45, 45, 45);
    final int[] x = new int[GAME_UNITS];
    final int[] y = new int[GAME_UNITS];
    int bodyParts = 6;
    int applesEaten;
    int appleX;
    int appleY;
    char direction = 'D';
    boolean running = false;
    Timer timer;
    Random random;

    GamePanel(){
        random = new Random();
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.black);
        this.setFocusable(true);
        this.addKeyListener(new MyKeyAdapter());
        startGame();
    }

    public void startGame(){
        // Reinitialise les variables du jeu
        newApple();
        running = true;
        bodyParts = INITIAL_BODY_PARTS;
        applesEaten = 0;
        direction = 'D';

        // Reinitialise la position du serpent
        for(int i = 0; i < bodyParts; i++){
            x[i] = 0;
            y[i] = 0;
        }
        // Position initial du serpent
        for(int i = 0; i < bodyParts; i++){
            x[i] = SCREEN_WIDTH/2 - i * UNIT_SIZE;
            y[i] = SCREEN_HEIGHT/2;
        }

        if(timer != null){
            timer.stop();
        }
        timer = new Timer(GAME_SPEED_MS, this);
        timer.start();
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g){
        if(running){
            // Grille (intellection)
            for(int i = 0; i < SCREEN_HEIGHT/UNIT_SIZE; i++){
                g.setColor(GRID_COLOR);
                g.drawLine(i*UNIT_SIZE, 0, i*UNIT_SIZE, SCREEN_HEIGHT);
                g.drawLine(0, i*UNIT_SIZE, SCREEN_WIDTH, i*UNIT_SIZE);
            }

            g.setColor(Color.red);
            g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);

            for(int i = 0; i < bodyParts; i++){
                if(i == 0){
                    g.setColor(SNAKE_HEAD_COLOR);
                    g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
                }
                else{
                    g.setColor(SNAKE_BODY_COLOR);
                    g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
                }
            }

            g.setFont(new Font(GAME_FONT, Font.BOLD, 40));
            FontMetrics metrics = g.getFontMetrics(g.getFont());
            g.drawString("Score: " + applesEaten, (SCREEN_WIDTH - metrics.stringWidth("Score: " + applesEaten)) / 2, g.getFont().getSize());
        }
        else{
            gameOver(g);
        }
    }

    public void newApple(){
        appleX = random.nextInt((SCREEN_WIDTH/UNIT_SIZE))*UNIT_SIZE;
        appleY = random.nextInt((SCREEN_HEIGHT/UNIT_SIZE))*UNIT_SIZE;
    }

    public void move(){
        for(int i = bodyParts; i > 0; i--){
            x[i] = x[i-1];
            y[i] = y[i-1];
        }
        switch (direction){
            case 'U':
                y[0] = y[0] - UNIT_SIZE;
                break;
            case 'D':
                y[0] = y[0] + UNIT_SIZE;
                break;
            case 'L':
                x[0] = x[0] - UNIT_SIZE;
                break;
            case 'R':
                x[0] = x[0] + UNIT_SIZE;
                break;
        }
    }

    public void checkApple(){
        if((x[0] == appleX) && (y[0] == appleY)){
            bodyParts++;
            applesEaten++;
            newApple();
        }
    }

    public void checkCollisions(){
        // Check if head collides with body (indices valides : 1 à bodyParts-1)
        for(int i = bodyParts - 1; i > 0; i--){
            if ((x[0] == x[i]) && (y[0] == y[i])) {
                running = false;
                break;
            }
        }
        // Check if head touches left border
        if (x[0] < 0){
            running = false;
        }
        // Check if head touches right border
        if (x[0] > SCREEN_WIDTH - UNIT_SIZE){
            running = false;
        }
        // Check if head touches top border
        if (y[0] < 0){
            running = false;
        }
        // Check if head touches bottom border
        if (y[0] > SCREEN_HEIGHT - UNIT_SIZE){
            running = false;
        }
        if(!running){
            timer.stop();
        }
    }

    public void gameOver(Graphics g){
        // Score
        g.setColor(Color.white);
        g.setFont(new Font(GAME_FONT, Font.BOLD, 40));
        FontMetrics metrics1 = g.getFontMetrics(g.getFont());
        g.drawString("Score: " + applesEaten, (SCREEN_WIDTH - metrics1.stringWidth("Score: " + applesEaten)) / 2, g.getFont().getSize());

        // Game Over text
        g.setColor(Color.red);
        g.setFont(new Font(GAME_FONT, Font.BOLD, 75));
        FontMetrics metrics2 = g.getFontMetrics(g.getFont());
        g.drawString("Game Over", (SCREEN_WIDTH - metrics2.stringWidth("Game Over")) / 2, SCREEN_HEIGHT/2);

        // Instructions pour recommencer
        g.setColor(Color.white);
        g.setFont(new Font(GAME_FONT, Font.BOLD, 30));
        FontMetrics metrics3 = g.getFontMetrics(g.getFont());
        g.drawString("Press SPACE to restart", (SCREEN_WIDTH - metrics3.stringWidth("Press SPACE to restart")) / 2, SCREEN_HEIGHT/2 + 80);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(running){
            move();
            checkApple();
            checkCollisions();
        }
        repaint();
    }

    public class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e){
            if(!running && e.getKeyCode() == KeyEvent.VK_SPACE){
                // Recommencer le jeu
                startGame();
                return;
            }

            if(!running) return;

            switch (e.getKeyCode()){
                case KeyEvent.VK_LEFT:
                    if(direction != 'R'){
                        direction = 'L';
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if(direction != 'L'){
                        direction = 'R';
                    }
                    break;
                case KeyEvent.VK_UP:
                    if(direction != 'D'){
                        direction = 'U';
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if(direction != 'U'){
                        direction = 'D';
                    }
                    break;
            }
        }
    }
}