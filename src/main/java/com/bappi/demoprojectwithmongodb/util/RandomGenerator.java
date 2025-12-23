package com.bappi.demoprojectwithmongodb.util;

import java.util.Random;

public class RandomGenerator {
    private static final String LETTERS = "abcdefghijklmnopqrstuvwxyz";
    private static final Random random = new Random();

    // Generate 4-letter lowercase string
    public static String randomCid() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            sb.append(LETTERS.charAt(random.nextInt(LETTERS.length())));
        }
        return sb.toString();
    }

    // Generate numeric proc_id of given length
    public static String randomProcId(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(random.nextInt(10)); // 0-9
        }
        return sb.toString();
    }
}
