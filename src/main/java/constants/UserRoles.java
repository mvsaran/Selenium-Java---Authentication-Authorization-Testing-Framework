package constants;

/**
 * User roles available in SauceDemo application
 */
public class UserRoles {
    public static final String STANDARD_USER = "standard_user";
    public static final String LOCKED_OUT_USER = "locked_out_user";
    public static final String PROBLEM_USER = "problem_user";
    public static final String PERFORMANCE_GLITCH_USER = "performance_glitch_user";
    public static final String DEFAULT_PASSWORD = "secret_sauce";
    
    // Error messages
    public static final String LOCKED_OUT_ERROR = "Epic sadface: Sorry, this user has been locked out.";
    public static final String INVALID_CREDENTIALS_ERROR = "Epic sadface: Username and password do not match any user in this service";
    public static final String USERNAME_REQUIRED_ERROR = "Epic sadface: Username is required";
    public static final String PASSWORD_REQUIRED_ERROR = "Epic sadface: Password is required";
}
