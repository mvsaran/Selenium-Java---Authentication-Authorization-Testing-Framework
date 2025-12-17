package utils;

import constants.UserRoles;

/**
 * Test data provider class
 */
public class TestData {

    public static class User {
        private String username;
        private String password;

        public User(String username, String password) {
            this.username = username;
            this.password = password;
        }

        public String getUsername() {
            return username;
        }

        public String getPassword() {
            return password;
        }
    }

    // Valid users
    public static User getStandardUser() {
        return new User(UserRoles.STANDARD_USER, UserRoles.DEFAULT_PASSWORD);
    }

    public static User getLockedOutUser() {
        return new User(UserRoles.LOCKED_OUT_USER, UserRoles.DEFAULT_PASSWORD);
    }

    public static User getProblemUser() {
        return new User(UserRoles.PROBLEM_USER, UserRoles.DEFAULT_PASSWORD);
    }

    public static User getPerformanceGlitchUser() {
        return new User(UserRoles.PERFORMANCE_GLITCH_USER, UserRoles.DEFAULT_PASSWORD);
    }

    // Invalid users
    public static User getInvalidUser() {
        return new User("invalid_user", "invalid_password");
    }

    public static User getUserWithInvalidPassword() {
        return new User(UserRoles.STANDARD_USER, "wrong_password");
    }

    public static User getEmptyUser() {
        return new User("", "");
    }

    public static User getSQLInjectionUser() {
        return new User("admin' OR '1'='1", "password");
    }
}
