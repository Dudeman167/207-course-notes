/**
 * Represents a quadrilateral whos vertices meet at right angles.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given width and height.
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Calculates the area of the rectangle.
   *
   * @return Returns the area of the rectangle.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the multiplier for the scaling of dimensions of the rectangle
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks whether this rectangle is larger than another rectangle.
   *
   * @param other another rectangle whose size is being compared.
   * @return whether this rectangle is larger than the other as a boolean
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
