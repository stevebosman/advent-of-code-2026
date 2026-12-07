package uk.co.stevebosman.aoc26.day07;

import uk.co.stevebosman.aoc26.util.Coordinate;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface Location {
  String getId();
  Optional<Coordinate> getCoordinate(final Map<String, List<Location>> locations);
  boolean isFinal();
}
