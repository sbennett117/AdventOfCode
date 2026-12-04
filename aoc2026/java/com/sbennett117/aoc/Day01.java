package com.sbennett117.aoc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day01 {
    private static final Logger log = LoggerFactory.getLogger(Day01.class);

    public int partOne() {
        List<String> inputs = getInputs();
        var counts = getCounts(inputs);
        return counts.reversed().subList(0, 3).stream().map(Map.Entry::getKey).reduce((c, e) -> c * e).get();
    }

    public int partTwo() {
        List<String> inputs = getInputs();
        var counts = getCounts(inputs);
        return counts.subList(0, 3).stream().map(Map.Entry::getKey).reduce((c, e) -> c * e).get();
    }

    private List<String> getInputs() {
        try {
            var file = this.getClass().getResource("Day01.txt").getFile();
            BufferedReader reader = new BufferedReader(new FileReader(file));
            return reader.readAllLines();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Map.Entry<Integer, Integer>> getCounts(List<String> inputs) {
        Map<Integer, Integer> counts = new HashMap<>();
        inputs.stream().map(Integer::valueOf).forEach(
                integer -> counts.put(integer, counts.getOrDefault(integer, 0) + 1)
        );
        List<Map.Entry<Integer, Integer>> entryList = new ArrayList<>(counts.entrySet());
        entryList.sort(Map.Entry.comparingByValue());
        return entryList;
    }

    static void main() {
        log.info("Day 01 part one: {}", new Day01().partOne());
        log.info("Day 01 part two: {}", new Day01().partTwo());
    }
}
