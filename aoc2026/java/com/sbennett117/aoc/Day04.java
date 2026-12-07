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
        List<String> input = List.of("""
                rgbrgbrgbr
                ?rv
                o??v???y
                ??bg?v??
                ??b?????
                ???
                """.split("\n"));
        return input.stream().map(this::evaluateBarcode).reduce(Integer::sum).orElse(0);
    }

    private int evaluateBarcode(String barcode) {
        log.info("Checking {}", barcode);
        List<Character> characters = barcode.chars().mapToObj(c -> (char) c).toList();
        if (characters.contains('?')) {
            if (characters.stream().allMatch(c -> c.equals('?'))) {
                log.info("{} contains only wildcards", barcode);
                return 1;
            }
            var islands = island.matcher(barcode).results().filter(MatchResult::hasMatch).toList();
            if (islands.size() == 1) {
                log.info("{} contains wildcards and one group of chars {}", barcode, islands.getFirst().group());
                return islands.getFirst().group().length();
            }
        }
        for (int i = 0; i < barcode.length(); i++) {
            for (int j = 1; j + i < barcode.length(); j++) {
                if (evaluateMatch(i, j, barcode)) return j;
            }
        }
        return 0;
    }

    private boolean evaluateMatch(int start, int length, String barcode) {
        int partition = 1;
        while (start + length * (partition + 1) < barcode.length()) {
            for (int i = 0; i < length; i++) {
                if (!matchChars(barcode.charAt(start + i), barcode.charAt(start + i + length * partition)))
                    return false;
            }
            partition += 1;
        }
        log.info("{} match found: {}", barcode, barcode.substring(start, length));
        return true;
    }

    private boolean matchChars(char a, char b) {
        return a == '?' || b == '?' || a == b;
    }

    static void main() {
        log.info("Result 1: {}", new Day04().partOne());
    }
}
