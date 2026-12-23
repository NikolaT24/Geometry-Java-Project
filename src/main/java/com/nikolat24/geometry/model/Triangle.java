package com.nikolat24.geometry.model;

import com.nikolat24.geometry.util.Epsilon;
import com.nikolat24.geometry.util.GeometryException;
import java.math.BigDecimal;
import java.math.MathContext;

public record Triangle(Point2D a, Point2D b, Point2D c) {
  public Triangle {
    if (Epsilon.isZero(a.signedDoubleArea(b, c))) {
      throw new GeometryException("Triangle points must not be collinear");
    }
  }

  public double area() {
    return a.signedDoubleArea(b, c).abs().divide(BigDecimal.valueOf(2)).doubleValue();
  }

  public double perimeter() {
    return a.distanceTo(b) + b.distanceTo(c) + c.distanceTo(a);
  }

  public Point2D centroid() {
    return new Point2D(mean(a.x(), b.x(), c.x()), mean(a.y(), b.y(), c.y()));
  }

  private static double mean(double a, double b, double c) {
    BigDecimal sum = BigDecimal.valueOf(a).add(BigDecimal.valueOf(b)).add(BigDecimal.valueOf(c));
    return sum.divide(BigDecimal.valueOf(3), MathContext.DECIMAL128).doubleValue();
  }

  private static Vector2D unitDirection(Point2D from, Point2D to) {
    double dx = to.x() - from.x();
    double dy = to.y() - from.y();
    // Halve both axes before subtraction if the full displacement overflows.
    if (!Double.isFinite(dx) || !Double.isFinite(dy)) {
      dx = to.x() / 2 - from.x() / 2;
      dy = to.y() / 2 - from.y() / 2;
    }
    return new Vector2D(dx, dy).normalize();
  }

  public boolean isRight() {
    // Test the cosine of each angle so that the tolerance is independent of scale.
    Vector2D ab = unitDirection(a, b);
    Vector2D bc = unitDirection(b, c);
    Vector2D ca = unitDirection(c, a);
    return Epsilon.isZero(ab.dot(bc)) || Epsilon.isZero(bc.dot(ca)) || Epsilon.isZero(ca.dot(ab));
  }
}
