package com.demoblaze.utils;

import java.util.UUID;

public class TestDataUtil {
    public static String getRandomUsername() {
        return "user_" + UUID.randomUUID().toString().substring(0, 8);
    }

    public static String getRandomPassword() {
        return "pass_" + UUID.randomUUID().toString().substring(0, 8);
    }
}
