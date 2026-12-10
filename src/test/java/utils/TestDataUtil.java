package utils;

public class TestDataUtil {

    public static String generateUniqueEmail() {
        return "user_" + System.currentTimeMillis() + "@test.com";
    }
}