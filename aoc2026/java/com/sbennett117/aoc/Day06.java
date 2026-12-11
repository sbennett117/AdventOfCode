package com.sbennett117.aoc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day06 {
    private static final Logger log = LoggerFactory.getLogger(Day06.class);

    private final Map<Integer, Set<Integer>> connections;

    public Day06() {
        connections = new HashMap<>();
        List<String> input = new Utils().readInput("Day06.txt");
        for (String s : input) {
            String[] splitStr = s.split("-");
            Integer a = Integer.parseInt(splitStr[0]);
            String[] bs = splitStr[1].split(",");
            for (String b : bs) {
                Integer bInt = Integer.parseInt(b);
                if (connections.containsKey(a)) connections.get(a).add(bInt);
                else connections.put(a, new HashSet<>(List.of(bInt)));

                if (connections.containsKey(bInt)) connections.get(bInt).add(a);
                else connections.put(bInt, new HashSet<>(List.of(a)));
            }
        }
    }

    public int partOne() {
        // find a corner
        Integer corner = connections.entrySet().stream().filter(e -> e.getValue().size() == 2).findFirst().get().getKey();
        // map those two axes
        List<List<Integer>> edges = connections.get(corner).stream().map(i -> mapEdge(corner, i)).toList();
        // scan one of those row-by-row to build the grid
        List<List<Integer>> rows = buildGrid(edges.getFirst(), edges.getLast());

        return rows.get(Math.floorDiv(rows.size(), 2)).get(Math.floorDiv(rows.getFirst().size(), 2));
    }

    public String partTwo() {
        List<Integer> corners = connections.entrySet().stream().filter(e -> e.getValue().size() == 2).map(Map.Entry::getKey).toList();

        for (Integer corner : corners) {
            // map those two axes
            List<List<Integer>> edges = connections.get(corner).stream().map(i -> mapEdge(corner, i)).toList();
            // scan one of those row-by-row to build the grid
            List<List<Integer>> rows = buildGrid(edges.getFirst(), edges.getLast());

            if (checkOrientation(rows)) {
                log.info("Match found! Origin at corner {}", corner);
                var pointD = findID(rows, 2026);
                return "%s,%s".formatted(pointD[0] + 5, pointD[1] + 26);
            }

            // invert the grid and try again
            rows = buildGrid(edges.getLast(), edges.getFirst());

            if (checkOrientation(rows)) {
                log.info("Match found! Origin (inverted) at corner {}", corner);
                var pointD = findID(rows, 2026);
                return "%s,%s".formatted(pointD[0] + 20, pointD[1] + 26);
            }
        }

        return "No orientation valid";
    }

    private boolean checkOrientation(List<List<Integer>> rows) {
        Integer[] pointA = findID(rows, 1);
        Integer[] pointB = findID(rows, 2); // should be 18 "left" and 29 "down" from A
        Integer[] pointC = findID(rows, 3); // should be 9 "right" and 5 "down" from A
        log.info("({},{}),({},{}),({},{})",
                pointA[0] + 20, pointA[1] + 26, pointB[0] + 20, pointB[1] + 26, pointC[0] + 20, pointC[1] + 26);

        return pointA[0] - pointB[0] == 18
                && pointA[1] - pointB[1] == -29
                && pointA[0] - pointC[0] == -9
                && pointA[1] - pointC[1] == -5;
    }

    private Integer[] findID(List<List<Integer>> rows, int target) {
        for (int i = 0; i < rows.size(); i++) {
            if (rows.get(i).contains(target)) return new Integer[]{i, rows.get(i).indexOf(target)};
        }
        return new Integer[0];
    }

    private List<List<Integer>> buildGrid(List<Integer> top, List<Integer> side) {
        // scan one of those row-by-row
        List<List<Integer>> rows = new ArrayList<>(List.of(top));
        for (int i = 1; i < rows.getFirst().size() - 1; i++) {
            rows.add(mapRow(side.get(i), rows.getLast()));
        }
        rows.add(mapEdge(side.getLast(), side.get(side.size() - 2)));

        return rows;
    }

    private List<Integer> mapEdge(Integer startCorner, Integer next) {
        List<Integer> edge = new ArrayList<>(List.of(startCorner, next));
        while(connections.get(edge.getLast()).size() == 3) {
            for (Integer i : connections.get(edge.getLast())) {
                if (!i.equals(edge.get(edge.size() - 2)) && connections.get(i).size() < 4) {
                    edge.add(i);
                    break;
                }
            }
        }

        return edge;
    }

    private List<Integer> mapRow(Integer start, List<Integer> previousRow) {
        // start should have one connection with four connections - that's our second element
        Integer next = connections.get(start).stream().filter(i -> connections.get(i).size() == 4).findFirst().get();

        List<Integer> row = new ArrayList<>(List.of(start, next));
        for (int i = 1; i < previousRow.size() - 1; i++) {
            // get the connections of both this and the next one down-and-along
            // there should be an overlap of one - that's the new next
            var target = connections.get(previousRow.get(i + 1));
            var newCell = connections.get(row.get(i))
                    .stream()
                    .filter(j -> target.contains(j) && !previousRow.contains(j))
                    .toList();
            if (newCell.size() == 1) row.add(newCell.getFirst());
            else throw new IllegalStateException();
        }
        return row;
    }

    static void main() {
        Day06 d6 = new Day06();
        log.info("Result 1: {}", d6.partOne());
        log.info("Result 2: {}", d6.partTwo());
    }
}
