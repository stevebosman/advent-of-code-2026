package uk.co.stevebosman.aoc26.day07;

import uk.co.stevebosman.aoc26.util.Coordinate;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day07 {
  private final Map<String, List<Location>> locations;

  public Day07(final List<String> locations) {
    this.locations = locations.stream().map(LocationFactory::toLocation).collect(Collectors.groupingBy(
            Location::getId
    ));
  }

  public Coordinate shovelLocation() {
    final Coordinate shovelCoordinate = locations.get("SHOVEL").getFirst().getCoordinate(locations).get();
    return shovelCoordinate;
  }
}
