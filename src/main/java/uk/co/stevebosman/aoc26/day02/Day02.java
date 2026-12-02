package uk.co.stevebosman.aoc26.day02;

import java.util.ArrayList;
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
        distance += Waypoint.values().length;
      } else if (lastWaypointId < nextWaypointId) {
        distance += nextWaypointId - lastWaypointId;
      } else {
        distance += 6 - (lastWaypointId - nextWaypointId);
      }
      lastWaypointId = nextWaypointId;
    }

    return distance;
  }
}
