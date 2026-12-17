class User {

    String username;
    int attempts;
    boolean locked;

    static int maxAttempts;
    static String securityPolicy;

    // Static block
    static {
        maxAttempts = 3;
        securityPolicy = "Maximum 3 Login Attempts";
        System.out.println("Security Policy Loaded Successfully!");
    }

    User(String name) {
        username = name;
        attempts = 0;
        locked = false;
    }

    void login(boolean correctPassword) {

        if (!checkEligibility(this)) {
            System.out.println(username + " account is locked.");
            return;
        }

        if (correctPassword) {
            System.out.println(username + " login successful.");
            attempts = 0;
        } else {
            attempts++;

            System.out.println(username + " incorrect password.");
            System.out.println("Attempts: " + attempts);

            if (attempts >= maxAttempts) {
                locked = true;
                System.out.println(username + " account is locked.");
            }
        }
    }

    static boolean checkEligibility(User user) {
        return !user.locked && user.attempts < maxAttempts;
    }
}

public class LoginSecurity {
    public static void main(String[] args) {

        User u1 = new User("Nandhini");
        User u2 = new User("Rahul");
        User u3 = new User("Priya");

        System.out.println("\nLOGIN PROCESS");
        System.out.println("=============");

        // Successful login
        u1.login(true);

        // Incorrect password
        u2.login(false);
        u2.login(false);
        u2.login(false);

        // Attempt after account locking
        u2.login(true);

        // Another user login
        u3.login(false);
        u3.login(true);

        System.out.println("\nSECURITY CHECK");
        System.out.println("Nandhini Eligible: " +
                User.checkEligibility(u1));

        System.out.println("Rahul Eligible: " +
                User.checkEligibility(u2));

        System.out.println("Priya Eligible: " +
                User.checkEligibility(u3));
    }
}