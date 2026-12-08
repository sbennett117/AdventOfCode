package com.sbennett117.aoc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class Utils {
    public List<String> readInput(String filename) {
        try {
            var file = this.getClass().getResource(filename).getFile();
            BufferedReader reader = new BufferedReader(new FileReader(file));
            return reader.readAllLines();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
