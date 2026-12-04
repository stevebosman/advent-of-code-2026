package uk.co.stevebosman.aoc26.day02;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Day02 {
  public long distanceTravelled(final String rawInstructions) {
    final List<Integer> waypointIds = new ArrayList<>();
    for (int i = 0; i < rawInstructions.length(); i++) {
      waypointIds.add(Waypoint.toWaypoint(rawInstructions.charAt(i))
                              .ordinal());
    }

    int lastWaypointId = 0;
    long distance = 0L;
    for (final int nextWaypointId : waypointIds) {
      if (lastWaypointId == nextWaypointId) {
        distance += Waypoint.COUNT;
      } else if (lastWaypointId < nextWaypointId) {
        distance += nextWaypointId - lastWaypointId;
      } else {
        distance += Waypoint.COUNT - (lastWaypointId - nextWaypointId);
      }
      lastWaypointId = nextWaypointId;
    }

    return distance;
  }

  public long longestDistance(final String rawInstructions) {
    final List<Waypoint> waypoints = new ArrayList<>();
    for (int i = 0; i < rawInstructions.length(); i++) {
      waypoints.add(Waypoint.toWaypoint(rawInstructions.charAt(i)));
    }
    waypoints.sort(Comparator.comparingInt(Enum::ordinal));

    final String sortedInstruction = waypoints.reversed()
                                              .stream()
                                              .map(Waypoint::getCodeString)
                                              .reduce("", (s, c) -> s + c);
    // starting waypoint is the group of characters at the end which need to be moved to the front
    final int pos = sortedInstruction.indexOf(sortedInstruction.charAt(sortedInstruction.length() - 1));
    final String instruction = sortedInstruction.substring(pos) + sortedInstruction.substring(0, pos);

    return distanceTravelled(instruction);
  }
}
