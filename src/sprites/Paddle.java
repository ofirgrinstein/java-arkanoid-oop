// 322659285 Ofir Grinstein
package sprites;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import collision.Collidable;
import game.Game;
import geometry.Ball;
import geometry.Rectangle;
import geometry.Point;
import game.GameEnvironment;

import java.awt.Color;

/**
 * Paddle which represents the "player" & is controlled by the keyboard.
 * When the ball hits the paddle, it will change its direction.
 */
public class Paddle implements Sprite, Collidable {
    private final biuoop.KeyboardSensor keyboard;
    private Rectangle paddle;
    private final GameEnvironment gameEnvironment;

    private static final double EPSILON = 1e-6;
    static final int VELOCITY = 5;
    private static final int PADDLE_STATING_POINT_X = 350;
    private static final int PADDLE_STATING_POINT_Y = 555;
    private static final int PADDLE_WIDTH = 150;
    private static final int PADDLE_HEIGHT = 30;
    private static final int BOUNDRY_BLOCK_SIZE = 15;
    static final int SCREEN_WIDTH = 800;

    /**
     * Constructs new Paddle.
     *
     * @param gui             the given gui.
     * @param gameEnvironment the given GameEnvironment.
     */
    public Paddle(GUI gui, GameEnvironment gameEnvironment) {
        this.paddle = new Rectangle(new Point(PADDLE_STATING_POINT_X, PADDLE_STATING_POINT_Y),
                PADDLE_WIDTH, PADDLE_HEIGHT);
        this.gameEnvironment = gameEnvironment;
        this.keyboard = gui.getKeyboardSensor();
    }

    /**
     * Move the paddle to the left by its velocity and if the user press left.
     */
    public void moveLeft() {
        double currentX = paddle.getUpperLeft().getX();
        double newX = currentX - VELOCITY;
        if (newX <= BOUNDRY_BLOCK_SIZE) {
            newX = SCREEN_WIDTH - BOUNDRY_BLOCK_SIZE - PADDLE_WIDTH;
        }
        paddle = new Rectangle(new Point(newX, paddle.getUpperLeft().getY()), PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    /**
     * Move the paddle to the right by its velocity and if the user press left.
     */
    public void moveRight() {
        double currentX = paddle.getUpperLeft().getX();
        if (currentX + PADDLE_WIDTH >= SCREEN_WIDTH - BOUNDRY_BLOCK_SIZE - EPSILON) {
            paddle = new Rectangle(new Point(BOUNDRY_BLOCK_SIZE, paddle.getUpperLeft().getY()),
                    PADDLE_WIDTH, PADDLE_HEIGHT);
        } else {
            double newX = currentX + VELOCITY;
            paddle = new Rectangle(new Point(newX, paddle.getUpperLeft().getY()), PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    /**
     * Notify that Time has passed (so that they know to change their position / shape / appearance).
     */
    public void timePassed() {
        if (this.keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            this.moveLeft();
        }
        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            this.moveRight();
        }
    }

    /**
     * Draw the sprite to the given surface.
     *
     * @param d the DrawSurface to draw on.
     */
    public void drawOn(DrawSurface d) {
        d.setColor(Color.cyan);
        d.fillRectangle((int) paddle.getUpperLeft().getX(), (int) paddle.getUpperLeft().getY(),
                (int) paddle.getWidth(), (int) paddle.getHeight());
        d.setColor(Color.black);
        d.drawRectangle((int) paddle.getUpperLeft().getX(), (int) paddle.getUpperLeft().getY(),
                (int) paddle.getWidth(), (int) paddle.getHeight());
    }

    /**
     * Returns the collision rectangle of the object.
     *
     * @return the rectangle representing the collision area of the object
     */
    public Rectangle getCollisionRectangle() {
        return this.paddle;
    }

    /**
     * Called when a ball hits this object at a specific point.
     * Returns the new velocity the ball should have after the hit,
     * depending on how this object reacts to the collision.
     *
     * @param hitter          The hitting ball
     * @param collisionPoint  the point where the collision happened.
     * @param currentVelocity the ball's velocity before the hit.
     * @return the ball's new velocity after the collision.
     */
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) { //Divide the paddle to 5 regions.
        double regionWidth = paddle.getWidth() / 5;
        double speed = currentVelocity.getSpeed();

        double collisionX = collisionPoint.getX();
        double paddleX = paddle.getUpperLeft().getX();
        // find the region the collision occurred.
        int region = (int) ((collisionX - paddleX) / regionWidth);

        // ensure we didn't get value out of the range 0-4.
        if (region < 0) {
            region = 0;
        } else if (region > 4) {
            region = 4;
        }

        switch (region) {
            case 0: // left throw of the ball
                return Velocity.fromAngleAndSpeed(300, speed);
            case 1: // soft left throw of the ball
                return Velocity.fromAngleAndSpeed(330, speed);
            case 2: // middle region - keep its horizontal direction and only change its vertical one
                return new Velocity(currentVelocity.getDx(), -Math.abs(currentVelocity.getDy()));
            case 3: // soft right throw of the ball
                return Velocity.fromAngleAndSpeed(30, speed);
            case 4: // right throw of the ball
            default:
                return Velocity.fromAngleAndSpeed(60, speed);
        }
    }

    /**
     * Add this paddle to the game.
     *
     * @param g The game to add.
     */
    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}