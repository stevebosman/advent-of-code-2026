package uk.co.stevebosman.aoc26.day07;

import uk.co.stevebosman.aoc26.util.Coordinate;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class LocationFactory {
  public static Location toLocation(final String location) {
    if (location.contains("is at")) {
      final String[] parts = location.split(" is at ");
      final String[] coords = parts[1].split(",");
      final Coordinate coordinate = new Coordinate(Integer.parseInt(coords[0]), Integer.parseInt(coords[1]));
      return new IsAtLocation(parts[0], coordinate);
    } else if (location.contains("is between")) {
      final String[] parts = location.split(" is between ");
      final String[] neighbours = parts[1].split(" and ");
      return new IsBetweenLocation(parts[0], neighbours);
    } else {
      final String[] parts = location.split(" is ");
      final String[] fromParts = parts[1].split(" from ");
      final String[] offset = fromParts[0].split(",");
      return new IsFromLocation(parts[0], Integer.parseInt(offset[0]), Integer.parseInt(offset[1]), fromParts[1]);
    }
  }

  private static class IsFromLocation implements Location {
    final int offsetX;
    final int offsetY;
    final String offsetFromId;
    private final String id;
    private Coordinate coordinate;

    public IsFromLocation(final String id, final int offsetX, final int offsetY, final String offsetFromId) {
      this.id = id;
      this.offsetX = offsetX;
      this.offsetY = offsetY;
      this.offsetFromId = offsetFromId;
      coordinate = null;
    }

    @Override
    public String getId() {
      return id;
    }

    @Override
    public Optional<Coordinate> getCoordinate(final Map<String, List<Location>> locationsMap) {
      if (coordinate == null) {
        final List<Location> locations = locationsMap.get(offsetFromId);
        for (final Location location : locations) {
          location.getCoordinate(locationsMap)
                  .ifPresent(
                          c -> coordinate = new Coordinate(c.x() + offsetX, c.y() + offsetY)
                  );
        }
      }
      return Optional.ofNullable(coordinate);
    }

    @Override
    public boolean isFinal() {
      return coordinate != null;
    }
  }

  private static class IsBetweenLocation implements Location {
    private final String id;
    private final String[] neighbours;
    private Coordinate coordinate;

    public IsBetweenLocation(final String id, final String[] neighbours) {
      this.id = id;
      this.neighbours = neighbours;
      coordinate = null;
    }

    @Override
    public String getId() {
      return id;
    }

    @Override
    public Optional<Coordinate> getCoordinate(final Map<String, List<Location>> locationsMap) {
      if (coordinate == null) {
        locationsMap.get(neighbours[0])
                    .forEach(
                            l1 ->
                                    l1.getCoordinate(locationsMap)
                                      .ifPresent(
                                              c1 ->
                                                      locationsMap.get(neighbours[1])
                                                                  .forEach(
                                                                          l2 ->
                                                                                  l2.getCoordinate(locationsMap)
                                                                                    .ifPresent(
                                                                                            c2 -> coordinate = new Coordinate(
                                                                                                    (c1.x() + c2.x()) / 2,
                                                                                                    (c1.y() + c2.y()) / 2)
                                                                                    )

                                                                  )
                                      )

                    );

      }
      return Optional.ofNullable(coordinate);
    }

    @Override
    public boolean isFinal() {
      return coordinate != null;
    }
  }

  private static class IsAtLocation implements Location {
    private final String id;
    private final Coordinate coordinate;

    public IsAtLocation(final String id, final Coordinate coordinate) {
      this.id = id;
      this.coordinate = coordinate;
    }

    @Override
    public String getId() {
      return id;
    }

    @Override
    public Optional<Coordinate> getCoordinate(final Map<String, List<Location>> locations) {
      return Optional.of(coordinate);
    }

    @Override
    public boolean isFinal() {
      return true;
    }
  }
}
