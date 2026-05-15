// 322659285 Ofir Grinstein
package game;

import biuoop.DrawSurface;
import biuoop.GUI;
import collision.Collidable;
import geometry.Ball;
import geometry.Point;
import sprites.SpriteCollection;
import sprites.Block;
import sprites.Paddle;
import sprites.Sprite;
import sprites.ScoreIndicator;
import sprites.Velocity;

import java.awt.Color;
import java.util.Random;

/**
 * Game class holds the sprites and the collidables, and will be in charge of the animation.
 */
public class Game {
    //Constants
    static final int WIDTH = 800;
    static final int HEIGHT = 600;
    static final int ROW_NUM_OF_OBSTACLE_BLOCKS = 6;
    static final int NUM_OF_BLOCKS_TO_START = 12;
    static final int BLOCK_BOUNDARY_SIZE = 15;
    static final int OBSTACLE_BLOCK_WIDTH = 50;
    static final int OBSTACLE_BLOCK_HEIGHT = 30;
    static final int NUM_OF_BALLS = 3;

    private final GUI gui;
    private final SpriteCollection sprites;
    private final GameEnvironment environment;
    private final BlockRemover blockRemover;
    private final Counter blockCounter;
    private final BallRemover ballRemover;
    private final Counter ballCounter;
    private final Counter score;
    private final ScoreTrackingListener scoreTrackingListener;

    /**
     * Create new game with new sprite collection and game environment.
     */
    public Game() {
        gui = new GUI("Ofir's Game", WIDTH, HEIGHT);
        sprites = new SpriteCollection();
        environment = new GameEnvironment();
        blockCounter = new Counter();
        ballCounter = new Counter();
        score = new Counter();
        blockRemover = new BlockRemover(this, blockCounter);
        ballRemover = new BallRemover(this, ballCounter);
        scoreTrackingListener = new ScoreTrackingListener(score);
    }

    /**
     * Add collidable object to the environment.
     *
     * @param c The collidable object.
     */
    public void addCollidable(Collidable c) {
        environment.addCollidable(c);
    }

    /**
     * Add Sprite object to the collection.
     *
     * @param s The Sprite object.
     */
    public void addSprite(Sprite s) {
        sprites.addSprite(s);
    }

    /**
     * Initialize a new game: setting up the game -- creating the GUI, adding the blocks in a nice pattern,
     * adding the ball (associating the ball with the GameEnvironment),
     * adding any other game objects (such as the paddle).
     */
    public void initialize() {
        createBalls();
        createColorizedBlocks();
        Paddle paddle = new Paddle(gui, environment);
        paddle.addToGame(this);
        createBoundaries();
        ScoreIndicator scoreIndicator = new ScoreIndicator(score);
        scoreIndicator.addToGame(this);
    }

    /**
     * The function creates blocks presented as the game boundaries.
     * and add the boundaries to the game
     * addToGame method add the object to the sprite collection and defined it as collidable.
     */
    public void createBoundaries() {
        Block scoreBoundary = new Block(new Point(0, 0), WIDTH, BLOCK_BOUNDARY_SIZE, Color.WHITE);
        Block leftBoundary = new Block(new Point(0, 0), BLOCK_BOUNDARY_SIZE, HEIGHT, Color.GRAY);
        Block rightBoundary = new Block(new Point(WIDTH - BLOCK_BOUNDARY_SIZE, 0),
                BLOCK_BOUNDARY_SIZE, HEIGHT, Color.GRAY);
        Block topBoundary = new Block(new Point(0, BLOCK_BOUNDARY_SIZE), WIDTH, BLOCK_BOUNDARY_SIZE, Color.GRAY);
        Block bottomBoundary = new Block(new Point(0, HEIGHT - BLOCK_BOUNDARY_SIZE),
                WIDTH, BLOCK_BOUNDARY_SIZE, Color.GRAY);
        scoreBoundary.setBlockBoundary(true);
        leftBoundary.setBlockBoundary(true);
        rightBoundary.setBlockBoundary(true);
        topBoundary.setBlockBoundary(true);
        bottomBoundary.setBlockBoundary(true);
        leftBoundary.addToGame(this);
        rightBoundary.addToGame(this);
        topBoundary.addToGame(this);
        scoreBoundary.addToGame(this);
        bottomBoundary.addHitListener(this.ballRemover); // "death region"
        bottomBoundary.setBlockDeathRegion(true);
        bottomBoundary.addToGame(this);
    }

    /**
     * The function creates colorized blocks presented as the obstacles.
     * and add the blocks to the game.
     */
    public void createColorizedBlocks() {
        Block block;
        int counter = NUM_OF_BLOCKS_TO_START;
        double width = OBSTACLE_BLOCK_WIDTH, height = OBSTACLE_BLOCK_HEIGHT;
        double xOfBlocks = WIDTH - width - BLOCK_BOUNDARY_SIZE, yOfBlocks = 2 * height; // The first block coordinates.

        for (int i = 0; i < ROW_NUM_OF_OBSTACLE_BLOCKS; i++) {
            Color color = randomColor();
            for (int j = 0; j < counter; j++) {
                block = new Block(new Point(xOfBlocks, yOfBlocks), width, height, color);
                block.addToGame(this);
                blockCounter.increase(1);
                xOfBlocks = xOfBlocks - width;
                block.addHitListener(blockRemover);
                block.addHitListener(scoreTrackingListener);
            }
            xOfBlocks = WIDTH - width - BLOCK_BOUNDARY_SIZE;
            yOfBlocks = yOfBlocks + height;
            counter--;
        }
    }

    /**
     * The function creates two balls and add the balls to the game in different starting points.
     */
    public void createBalls() {
        Random random = new Random();
        for (int i = 0; i < NUM_OF_BALLS; i++) {
            Ball ball = new Ball(new Point(300 + 100 * i, 400), 5, Color.black, environment);
            ballCounter.increase(1);
            ball.setVelocity(Velocity.fromAngleAndSpeed(180 + random.nextInt(50), 3));
            ball.setBoundaries(BLOCK_BOUNDARY_SIZE, WIDTH - BLOCK_BOUNDARY_SIZE,
                    BLOCK_BOUNDARY_SIZE, HEIGHT - BLOCK_BOUNDARY_SIZE);
            ball.addToGame(this);
        }
    }

    private Color randomColor() {
        Random rand = new Random();
        int r, g, b;
        r = rand.nextInt(256);
        g = rand.nextInt(256);
        b = rand.nextInt(256);
        return new Color(r, g, b);
    }

    /**
     * Run the game -- start the animation loop.
     * Go over all the sprites, and call drawOn and timePassed on each of them.
     */
    public void run() {
        biuoop.Sleeper sleeper = new biuoop.Sleeper();
        int framesPerSecond = 60;
        int millisecondsPerFrame = 1000 / framesPerSecond;
        while (blockCounter.getValue() > 0 && ballCounter.getValue() > 0) {
            long startTime = System.currentTimeMillis(); // timing
            DrawSurface d = gui.getDrawSurface();
            this.sprites.drawAllOn(d);
            gui.show(d);
            this.sprites.notifyAllTimePassed();

            // timing
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
        }
        if (blockCounter.getValue() == 0) {
            score.increase(100);
            System.out.println("You Win!\nYour score is: " + score.getValue());
        } else {
            System.out.println("Game Over.\nYour score is: " + score.getValue());
        }
        gui.close();
    }


    /**
     * Removes a collidable object from the game environment.
     *
     * @param c the Collidable to remove from the environment.
     */
    public void removeCollidable(Collidable c) {
        this.environment.removeCollidable(c);
    }

    /**
     * Removes a sprite from the game's sprite collection.
     *
     * @param s the Sprite to remove from the game.
     */
    public void removeSprite(Sprite s) {
        this.sprites.removeSprite(s);
    }
}