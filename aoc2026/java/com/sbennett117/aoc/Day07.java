package com.sbennett117.aoc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day07 {
    private static final Logger log = LoggerFactory.getLogger(Day07.class);

    List<String> input = new Utils().readInput("Day07.txt");

    public String partOne() {
        return resolveCoordinate("SHOVEL", new HashMap<>());
    }

    private String resolveCoordinate(String label, Map<String, String> knownCoords) {
        if (!knownCoords.containsKey(label)) {
            var instructions = input.stream().filter(i -> i.startsWith(label + " ")).toList();
            if (instructions.isEmpty()) throw new IllegalStateException("No instruction exists for label " + label);
            for (String instruction : instructions) {
                try {
                    knownCoords.put(label, resolveInstruction(instruction.split(" "), knownCoords));
                } catch (Exception e) {
                    log.error("Caught exception, ignoring:", e);
                }
            }
        }
        log.info("{} is at {}", label, knownCoords.get(label));
        return knownCoords.get(label);
    }

    private String resolveInstruction(String[] instruction, Map<String, String> knownCoords) {
        if (instruction[2].equals("at"))
            return (instruction[3]);
        else if (instruction[3].equals("from")) {
            String[] targetCoord = resolveCoordinate(instruction[4], knownCoords).split(",");
            String[] distance = instruction[2].split(",");

            return "%d,%d".formatted(
                    Integer.parseInt(targetCoord[0]) + Integer.parseInt(distance[0]),
                    Integer.parseInt(targetCoord[1]) + Integer.parseInt(distance[1])
            );
        }
        else if (instruction[2].equals("between")) {
            String[] pointA = resolveCoordinate(instruction[3], knownCoords).split(",");
            String[] pointB = resolveCoordinate(instruction[5], knownCoords).split(",");

            return "%d,%d".formatted(
                    (Integer.parseInt(pointA[0]) + Integer.parseInt(pointB[0])) / 2,
                    (Integer.parseInt(pointA[1]) + Integer.parseInt(pointB[1])) / 2
            );
        }
        else throw new IllegalStateException("Invalid instruction " + String.join(",", instruction));
    }

    static void main() {
        log.info(new Day07().partOne());
    }
}
