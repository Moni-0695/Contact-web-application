package util;

import java.util.UUID;

public class RandomEmailGenerator {

    public static String generateRandomEmail() {
        return "user_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }
}