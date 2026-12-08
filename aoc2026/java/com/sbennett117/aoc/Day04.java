package com.sbennett117.aoc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

public class Day04 {
    private static final Logger log = LoggerFactory.getLogger(Day04.class);
    private final Pattern island = Pattern.compile("[roygbv]+");

    public int partOne() {
        List<String> input = new Utils().readInput("Day04.txt");
        return input.stream().map(this::evaluateBarcode).reduce(Integer::sum).orElse(0);
    }

    private int evaluateBarcode(String barcode) {
        List<Character> characters = barcode.chars().mapToObj(c -> (char) c).toList();
        if (characters.contains('?')) {
            if (characters.stream().allMatch(c -> c.equals('?'))) {
                log.info("{}\t1\tOnly wildcards", barcode);
                return 1;
            }
            if (characters.stream().distinct().count() == 2) {
                log.info("{}\t1\tOnly wildcards and one char", barcode);
                return 1;
            }
            var islands = island.matcher(barcode).results().filter(MatchResult::hasMatch).toList();
            if (islands.size() == 1) {
                String match = islands.getFirst().group();
                log.info("{}\t{}\tOne island {}", barcode, match.length(), match);
                return match.length();
            }
        }
        for (int i = 2; i < barcode.length(); i++) {
            String match = evaluateMatch(i, barcode);
            if (!match.isEmpty()) {
                log.info("{}\t{}\tMatch found {}", barcode, match.length(), match);
                return match.length();
            }
        }
        log.info("{} has no matches", barcode);
        return barcode.length();
    }

    private String evaluateMatch(int length, String barcode) {
        for (int i = 0; i < length; i++) {
            char target = barcode.charAt(i);
            for (int j = i + length; j < barcode.length(); j += length) {
                if (target == '?') target = barcode.charAt(j);
                else if (!matchChars(target, barcode.charAt(j))) return "";
            }
        }
        return barcode.substring(0, length);
    }

    private boolean matchChars(char a, char b) {
        return a == '?' || b == '?' || a == b;
    }

    static void main() {
        log.info("Result 1: {}", new Day04().partOne());
    }
}
