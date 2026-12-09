
/**
 * Rectangle with a width "width" and a height "height".
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with width and height.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of the rectangle.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the multiplier applied to width and height.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns true if this rectangle has a larger area than other.
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
