# Working on Geometry Lab

- Target Java 17. Keep computational geometry in the model and algorithm packages so the CLI and Swing canvas share the same results. Keep Swing mutations on the event dispatch thread.
- The monotone chain uses the sign of `signedDoubleArea` for turns. Preserve the treatment of duplicate points and collinear edge points. Exercise nearly collinear inputs and large finite coordinates when changing predicates.
- Add numerical regressions to `GeometryBoundaryTest` or `GeometryInvariantsTest`. Run `mvn --batch-mode --no-transfer-progress clean verify` and `java -jar target/geometry-lab-1.0.0.jar`. Use the existing Xvfb job for desktop interaction in CI.
