package com.sbennett117.aoc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class Day03 {
    private static final Logger log = LoggerFactory.getLogger(Day03.class);

    public int partOne() {
        String[] input = readInput().toArray(new String[0]);
        int count = 0;
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[0].length(); j++) {
                if (input[i].charAt(j) == '#') count += scanForSquares(input, i, j);
            }
        }

        return count;
    }

    public int partTwo() {
        String[] input = readInput().toArray(new String[0]);
        int count = 0;
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[0].length(); j++) {
                if (input[i].charAt(j) == '#') {
                    count += scanForNonGridSquares(input, i, j);
                }
            }
        }

        return count;
    }

    private int scanForSquares(String[] input, int startX, int startY) {
        int count = 0;
        for (int i = 1; i + startX < input.length && i + startY < input[0].length(); i++) {
            if (input[startX].charAt(startY + i) == '#' && input[startX + i].charAt(startY) == '#' && input[startX + i].charAt(startY + i) == '#') {
                count += 1;
            }
        }
        return count;
    }

    private int scanForNonGridSquares(String[] input, int x1, int y1) {
        int count = 0;
        for (int height = 1; height + x1 < input.length; height++) {
            for (int width = 0; width + y1 < input[0].length(); width++) {
                int x2 = x1 + height;
                int y2 = y1 + width;
                int x3 = x2 + width;
                int y3 = y2 - height;
                int x4 = x1 + width;
                int y4 = y1 - height;
                if (input[x2].charAt(y2) == '#' && x3 < input.length && y3 >= 0 && input[x3].charAt(y3) == '#'
                        && x4 < input.length && y4 >= 0 && input[x4].charAt(y4) == '#')
                    count++;
            }
        }
        return count;
    }

    private List<String> readInput() {
        try {
            var file = this.getClass().getResource("Day03.txt").getFile();
            BufferedReader reader = new BufferedReader(new FileReader(file));
            return reader.readAllLines();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        log.info("Result 1: {}", new Day03().partOne());
        log.info("Result 2: {}", new Day03().partTwo());
    }
}
