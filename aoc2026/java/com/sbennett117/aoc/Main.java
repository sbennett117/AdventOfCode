package com.sbennett117.aoc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    static void main() {
        log.info("Day 01 part one: {}", new Day01().partOne());
        log.info("Day 01 part two: {}", new Day01().partTwo());
    }
}
