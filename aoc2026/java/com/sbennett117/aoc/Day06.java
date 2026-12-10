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
        // scan one of those row-by-row
        List<List<Integer>> rows = new ArrayList<>(List.of(edges.getFirst()));
        log.info(rowToString(rows.getLast()));
        for (int i = 1; i < rows.getFirst().size() - 1; i++) {
            rows.add(mapRow(edges.getLast().get(i), rows.getLast()));
            log.info("{}: {}", i, rowToString(rows.getLast()));
        }

        return rows.get(Math.floorDiv(rows.size(), 2)).get(Math.floorDiv(rows.getFirst().size(), 2));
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

    private String rowToString(List<Integer> row) {
        return String.join("-", row.stream().map(String::valueOf).toList());
    }

    static void main() {
        Day06 d6 = new Day06();
        log.info("Result 1: {}", d6.partOne());
    }
}
