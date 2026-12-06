/**
 * A class Rectangle. A Rectangle can be scaled by a factor or compared to another Rectangle
 * to determine which is larger.
 */

public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a new Rectangle with width {@code h} and height {@code h}.
   *
   * @param w the width of this rectangle
   * @param h the height of this rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the area of this rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle according to {@code factor}.
   *
   * @param factor the factor to scale the rectangle by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Return true iff this rectangle is larger than the rectangle {@code other}.
   *
   * @param other the rectangle to compare this rectangle to
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
