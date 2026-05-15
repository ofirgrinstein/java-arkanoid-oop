// 322659285 Ofir Grinstein
package geometry;

import biuoop.DrawSurface;
import collision.CollisionInfo;
import game.Game;
import game.GameEnvironment;
import sprites.Sprite;
import sprites.Velocity;

import java.awt.Color;

/**
 * The Ball class represents a ball in a 2D space
 * With a center point, radius, color, velocity and boundaries.
 */
public class Ball implements Sprite {
    // Constants
    private static final double EPSILON = 1e-6;
    private static final int SCREENWIDTH = 800;
    private static final int SCREENHEIGHT = 600;

    // Instance variables
    private Point center;
    private final int radius;
    private Color color;
    private Velocity velocity;
    private int xLeftBound;
    private int xRightBound;
    private int yUpperBound;
    private int yLowerBound;
    private final GameEnvironment gameEnvironment;

    /**
     * Constructs a new ball with the specified center point, radius, and color.
     *
     * @param center          the center point of the ball
     * @param radius          the radius of the ball
     * @param color           the color of the ball
     * @param gameEnvironment the given game environment
     */
    public Ball(Point center, int radius, Color color, GameEnvironment gameEnvironment) {
        this.center = new Point(center.getX(), center.getY());
        this.radius = radius;
        this.color = color;
        this.velocity = new Velocity(0, 0);
        this.xLeftBound = 0;
        this.xRightBound = SCREENWIDTH;
        this.yUpperBound = SCREENHEIGHT;
        this.yLowerBound = 0;
        this.gameEnvironment = gameEnvironment;

    }

    /**
     * Returns the x-coordinate of the ball's center.
     *
     * @return the x-coordinate of the ball's center
     */
    public int getX() {
        return (int) this.center.getX();
    }

    /**
     * Returns the y-coordinate of the ball's center.
     *
     * @return the y-coordinate of the ball's center
     */
    public int getY() {
        return (int) this.center.getY();
    }

    /**
     * Returns the center point of the ball.
     *
     * @return the center point of the ball
     */
    public Point getCenter() {
        return new Point(this.center.getX(), this.center.getY());
    }

    /**
     * Returns the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getSize() {
        return this.radius;
    }

    /**
     * Returns the color of the ball.
     *
     * @return the color of the ball
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * Returns the left boundary of the ball's movement.
     *
     * @return the left boundary
     */
    public int getLeftBound() {
        return this.xLeftBound;
    }

    /**
     * Returns the right boundary of the ball's movement.
     *
     * @return the right boundary
     */
    public int getRightBound() {

        return this.xRightBound;
    }

    /**
     * Returns the upper boundary of the ball's movement.
     *
     * @return the upper boundary
     */
    public int getUpperBound() {

        return this.yUpperBound;
    }

    /**
     * Returns the lower boundary of the ball's movement.
     *
     * @return the lower boundary
     */
    public int getLowerBound() {

        return this.yLowerBound;
    }

    /**
     * Returns the velocity of the ball.
     *
     * @return the velocity of the ball
     */
    public Velocity getVelocity() {
        return this.velocity;
    }

    /**
     * Draws the ball on the given DrawSurface.
     *
     * @param surface the DrawSurface to draw on.
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(this.getColor());
        surface.fillCircle(this.getX(), this.getY(), this.getSize());
        surface.drawCircle(this.getX(), this.getY(), this.getSize());
    }

    /**
     * Notify that Time has passed (so that they know to change their position / shape / appearance / etc.).
     */
    @Override
    public void timePassed() {
        moveOneStep();
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param v the new velocity
     */
    public void setVelocity(Velocity v) {
        this.velocity = new Velocity(v.getDx(), v.getDy());
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param dx the change in x
     * @param dy the change in y
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    /**
     * Sets a new center point for the ball.
     *
     * @param newC the new center point of the ball
     */
    public void setCenter(Point newC) {
        this.center = new Point(newC.getX(), newC.getY());
    }

    /**
     * Sets the boundaries for the ball's movement.
     *
     * @param xLeftBound  the left boundary
     * @param xRightBound the right boundary
     * @param yUpperBound the upper boundary
     * @param yLowerBound the lower boundary
     */
    public void setBoundaries(int xLeftBound, int xRightBound, int yUpperBound, int yLowerBound) {
        this.xLeftBound = xLeftBound;
        this.xRightBound = xRightBound;
        this.yUpperBound = yUpperBound;
        this.yLowerBound = yLowerBound;
    }

    /**
     * Calculates the trajectory of the ball.
     *
     * @return a line representing the trajectory.
     */
    public Line findTrajectory() {
        return new Line(center, new Point(center.getX() + velocity.getDx(), center.getY() + velocity.getDy()));
    }

    /**
     * Moves the ball one step, checking for collisions with the boundaries.
     */
    public void moveOneStep() {
        Line trajectory = findTrajectory();
        CollisionInfo collisionInfo = gameEnvironment.getClosestCollision(trajectory);
        if (collisionInfo == null) {
            this.center = this.getVelocity().applyToPoint(this.center);
        } else {
            Point upperLeft = collisionInfo.collisionObject().getCollisionRectangle().getUpperLeft();
            Point collisionPoint = collisionInfo.collisionPoint();
            setVelocity(collisionInfo.collisionObject().hit(this, collisionPoint, getVelocity()));
            // Check if the collision occurred on the left side

            if (Math.abs(upperLeft.getX() - collisionPoint.getX()) < EPSILON) {
                center = this.getVelocity().applyToPoint(new Point(collisionPoint.getX() - getSize(),
                        collisionPoint.getY()));
            } else if (Math.abs(upperLeft.getY() - collisionPoint.getY()) < EPSILON) {
                // Check if the collision occurred on the top side
                center = this.getVelocity().applyToPoint(new Point(collisionPoint.getX(), collisionPoint.getY()
                        - getSize()));

            } else if (Math.abs(collisionInfo.collisionObject().getCollisionRectangle().getWidth()
                    + upperLeft.getX() - collisionPoint.getX()) < EPSILON) {
                // Check if the collision occurred on the right side
                center = this.getVelocity().applyToPoint(new Point(collisionPoint.getX()
                        + getSize(), collisionPoint.getY()));

            } else if (Math.abs(collisionInfo.collisionObject().getCollisionRectangle().getHeight()
                    + upperLeft.getY() - collisionPoint.getY()) < EPSILON) {
                // Check if the collision occurred on the bottom side
                center = this.getVelocity().applyToPoint(new Point(collisionPoint.getX(),
                        collisionPoint.getY() + getSize()));
            }
        }
        if (gameEnvironment.isPointInsideCollidable(center)) {
            setVelocity(-velocity.getDx(), -velocity.getDy());
            center = getVelocity().applyToPoint(center);
        }
    }

    /**
     * This method will be in charge of adding the Ball to the game, calling the appropriate game methods.
     *
     * @param g the given game to add the ball
     */
    public void addToGame(Game g) {
        g.addSprite(this);
    }

    /**
     * Sets the color of the ball.
     *
     * @param color The new color of the ball.
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Removes the ball from the game.
     *
     * @param game The game to remove the ball from.
     */
    public void removeFromGame(Game game) {
        game.removeSprite(this);
    }
}

