package com.sbennett117.aoc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public class Day05 {
    private static final Logger log = LoggerFactory.getLogger(Day05.class);
    private static final String INPUT = "[oct] [1->9] [9] [/3] [0->5] [*9] [bksp] [*7] [4]";
    private final Set<String> buttons = Set.of(INPUT.substring(1, INPUT.length() - 1).split("] \\["));

    public int partOne() {
        return buttons.stream().flatMap(
                button -> {
                    Set<Integer> results = new HashSet<>();
                    Integer b1Result = pressButton(button, 0);
                    results.add(b1Result);

                    buttons.forEach(
                            b2 -> {
                                Integer b2Result = pressButton(b2, b1Result);
                                if (b2Result != null) {
                                    results.add(b2Result);

                                    buttons.forEach(
                                            b3 -> {
                                                Integer b3Result = pressButton(b3, b2Result);
                                                if (b3Result != null) {
                                                    results.add(b3Result);
                                                }
                                            }
                                    );
                                }
                            }
                    );
                    return results.stream();
                }
        ).distinct().reduce(Integer::sum).orElse(0);
    }

    public int partTwo() {
        Set<Integer> uniqueResults = new HashSet<>();
        Queue<Integer> toTest = new ArrayDeque<>();
        uniqueResults.add(0);
        toTest.add(0);

        while (toTest.peek() != null) {
            int current = toTest.poll();
            buttons.forEach(
                    button -> {
                        Integer result = pressButton(button, current);
                        if (result != null && result <= 9999 && uniqueResults.add(result)) {
                            toTest.add(result);
                        }
                    }
            );
        }

        return uniqueResults.stream().reduce(Integer::sum).orElse(0);
    }

    private Integer pressButton(String button, int current) {
        if (button.length() == 1) return numButton(button, current);
        else if (button.startsWith("*")) return multButton(button, current);
        else if (button.startsWith("/")) return divButton(button, current);
        else if (button.contains("->")) return swapButton(button, current);
        else if (button.equals("bksp")) return bkspButton(current);
        else if (button.equals("oct")) return Integer.valueOf(Integer.toOctalString(current));

        return 0;
    }

    private int numButton(String button, int current) {
        return Integer.parseInt(button) + current * 10;
    }

    private int multButton(String button, int current) {
        return Integer.parseInt(button.substring(1)) * current;
    }

    private int divButton(String button, int current) {
        return Math.floorDiv(current, Integer.parseInt(button.substring(1)));
    }

    private int bkspButton(int current) {
        return Math.floorDiv(current, 10);
    }

    private int swapButton(String button, int current) {
        char from = button.charAt(0);
        char to = button.charAt(3);

        return Integer.parseInt(String.valueOf(current).replace(from, to));
    }

    static void main() {
        log.info("{}", new Day05().partOne());
        log.info("{}", new Day05().partTwo());
    }
}
