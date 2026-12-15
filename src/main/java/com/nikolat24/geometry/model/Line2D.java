package com.nikolat24.geometry.model;

import com.nikolat24.geometry.util.Epsilon;
import com.nikolat24.geometry.util.GeometryException;

public record Line2D(Point2D point, Vector2D direction) {
  public Line2D {
    java.util.Objects.requireNonNull(point, "point");
    if (direction.dx() == 0 && direction.dy() == 0)
      throw new GeometryException("Line direction cannot be zero");
  }

  public static Line2D through(Point2D a, Point2D b) {
    return new Line2D(a, a.vectorTo(b));
  }

  public Point2D at(double t) {
    return point.add(direction.scale(t));
  }

  public boolean isParallel(Line2D other) {
    return Epsilon.isZero(direction.normalize().cross(other.direction.normalize()));
  }

  public double distanceTo(Point2D p) {
    return Math.abs(point.vectorTo(p).cross(direction.normalize()));
  }

  public Point2D projection(Point2D p) {
    Vector2D unit = direction.normalize();
    return point.add(unit.scale(point.vectorTo(p).dot(unit)));
  }
}
