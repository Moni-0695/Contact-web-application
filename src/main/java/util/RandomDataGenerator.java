package util;
import java.util.Random;

public class RandomDataGenerator {

    public static String generateRandomEmail() {
        String chars = "abcdefghijklmnopqrstuvwxyz1234567890";
        StringBuilder email = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 7; i++) {
            email.append(chars.charAt(random.nextInt(chars.length())));
        }
        return email + "@example.com";
    }

    public static String generateRandomName() {
        String[] names = {"Ravi", "Neha", "Amit", "Tina", "Rahul", "Divya", "Kiran", "Sneha"};
        return names[new Random().nextInt(names.length)];
    }

    public static String generatePhoneNumber() {
        Random random = new Random();
        int[] validStart = {7, 8, 9};
        StringBuilder phoneNumber = new StringBuilder();
        phoneNumber.append(validStart[random.nextInt(validStart.length)]);
        for (int i = 0; i < 9; i++) {
            phoneNumber.append(random.nextInt(10));
        }
        return phoneNumber.toString();
    }
}