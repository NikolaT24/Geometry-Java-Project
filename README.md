# Geometry Lab

A Java 17 library and command-line calculator for planar geometry. Give it a cloud of points and it returns the convex hull, area, perimeter and centroid. The library also handles lines, segments, circles and triangles.

[Try the interactive example](https://nikolatopalov.com/work/geometry-engine/) · [Algorithms](src/main/java/com/nikolat24/geometry/algorithms/GeometryAlgorithms.java) · [Tests](src/test/java/com/nikolat24/geometry)

## Run it

Use a JDK (17 or 21) and Maven 3.9. Run these commands from the directory containing `pom.xml`. Maven fetches the test and build dependencies on the first run. The resulting JAR has no external runtime dependencies.

```sh
mvn clean verify
java -jar target/geometry-lab-1.0.0.jar
java -jar target/geometry-lab-1.0.0.jar "0,0;4,0;0,3;1,1"
```

With no arguments, the demo builds a five-vertex hull of area **18** and computes the area of a 3–4–5 triangle. In the second example, the point (1, 1) lies inside the triangle. It drops out of the boundary, leaving this output.

```text
Hull: 0.0,0.0;4.0,0.0;0.0,3.0
Polygon[vertices=3, area=6.0, perimeter=12.0]
Centroid: (1.3333333333333333, 1.0)
```

![The five-point example on the left and a 3–4–5 triangle with one interior point on the right](docs/hulls.svg)

Quote the whole list. Separate points with semicolons and coordinates with a comma. Parentheses, decimal fractions and scientific notation are accepted. Use `--help` for a reminder. Invalid input exits with status 2. A malformed coordinate is reported with its point number.

## Use the library

```java
import com.nikolat24.geometry.engine.GeometryEngine;
import com.nikolat24.geometry.io.GeometryParser;

class Example {
    public static void main(String[] args) {
        var points = GeometryParser.points("0,0;4,0;4,2;0,1");
        var polygon = new GeometryEngine().hull(points);
        System.out.println(polygon.area());     // 6.0
        System.out.println(polygon.centroid()); // (2.2222222222222223, 0.7777777777777778)
    }
}
```

## Geometry conventions

- **Hull.** Andrew’s monotone chain sorts the points and walks the lower and upper boundaries in O(n log n) time. Vertices are listed counterclockwise from the leftmost, lowest point. Interior edge points and duplicates are omitted. The first point is not repeated at the end.
- **Degenerate input.** `GeometryAlgorithms.convexHull` returns an empty list, a single point or the two extreme endpoints when appropriate. `GeometryEngine.hull` requires a polygon and throws `GeometryException` if fewer than three boundary vertices remain.
- **Orientation.** The turn test takes the sign of a determinant computed with `BigDecimal.valueOf` on each finite double. Decimal points such as (0, 0), (0.1, 0.3) and (0.3, 0.9) stay on one line. The separate `areCollinear` query and triangle constructor use a tolerance of 10⁻⁹ on absolute doubled area.
- **Centers.** `Polygon` expects a simple ring in boundary order. The centroid weights signed triangles by area. Reversing the ring reverses the signed area and leaves the centroid unchanged. A zero-area ring has no area centroid. Self-intersections are not checked.
- **Lines.** Parallel and coincident lines have no unique intersection and return `Optional.empty()`. Normalized directions keep the 10⁻⁹ angular tolerance independent of direction length. Distance and vector operations use double precision, so intermediate differences and final results must fit in a double.

## Regression tests

The original triangle constructor read record fields before Java assigned them. The [constructor](src/main/java/com/nikolat24/geometry/model/Triangle.java) now validates its incoming vertices. The tests exercise the original crash, reversed vertices, decimal collinearity, projections at different scales and malformed input. A seeded test checks that every edge of each of 100 random hulls keeps all input points on the same side or on the edge.

The unused numbered formula helpers have been retired from the library. Their [original source](https://github.com/NikolaT24/Geometry-Java-Project/blob/115a8de84b952884e8e7d03e0422bc3c06f4c023/src/main/java/com/nikolat24/geometry/algorithms/GeometryFormulaCatalog.java) remains available for earlier experiments.
