package com.sbennett117.aoc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Day02 {
    private static final Logger log = LoggerFactory.getLogger(Day02.class);
    static final String PATTERN = "roygbv";

    public int partOne() {
        String input = 'r' + readInput();
        int distance = 0;
        for (int i = 1; i < input.length(); i++) {
            distance += distanceBetween(input.charAt(i-1), input.charAt(i));
        }
        return distance;
    }

    public int partTwo() {
        char current = 'r';
        var input = getCounts(readInput());
        int distance = 0;
        while (!input.isEmpty()) {
            char furthest = ' ';
            int maxDist = -1;
            for (char c : input.keySet()) {
                if (distanceBetween(current, c) > maxDist) {
                    furthest = c;
                    maxDist = distanceBetween(current, c);
                }
            }
            distance += maxDist;
            input.put(furthest, input.get(furthest) - 1);
            if (input.get(furthest) == 0) input.remove(furthest);
            current = furthest;
        }
        return distance;
    }

    private int distanceBetween(char from, char to) {
        int currIndex = PATTERN.indexOf(to);
        int prevIndex = PATTERN.indexOf(from);
        return currIndex > prevIndex ? currIndex - prevIndex : currIndex + 6 - prevIndex;
    }

    private String readInput() {
        try {
            var file = this.getClass().getResource("Day02.txt").getFile();
            BufferedReader reader = new BufferedReader(new FileReader(file));
            return reader.readAllLines().getFirst();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Map<Character, Integer> getCounts(String input) {
        Map<Character, Integer> counts = new HashMap<>();
        for (char c : input.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        return counts;
    }

    static void main() {
        log.info("Result 1: {}", new Day02().partOne());
        log.info("Result 2: {}", new Day02().partTwo());
    }
}
