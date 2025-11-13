package piece;
/**
 * The {@code Coordinate} class represents a point in a two-dimensional space.
 * It contains x and y coordinates and provides methods for accessing and modifying them.
 */
public class Coordinate {
    private int x; // The x-coordinate of the point
    private int y; // The y-coordinate of the point

    /**
     * Constructs a new Coordinate object with the specified x and y coordinates.
     *
     * @param x The x-coordinate of the point.
     * @param y The y-coordinate of the point.
     */
    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Constructs a new Coordinate object with default coordinates (0, 0).
     * Useful when coordinates are not explicitly provided.
     */
    public Coordinate() {
        // Default constructor with no parameters
    }

    /**
     * Gets the x-coordinate of the point.
     *
     * @return The x-coordinate of the point.
     */
    public int getX() {
        return x;
    }

    /**
     * Sets the x-coordinate of the point.
     *
     * @param x The new x-coordinate value.
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Gets the y-coordinate of the point.
     *
     * @return The y-coordinate of the point.
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the y-coordinate of the point.
     *
     * @param y The new y-coordinate value.
     */
    public void setY(int y) {
        this.y = y;
    }
}
