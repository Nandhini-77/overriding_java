class ApplicationConfiguration {

    static String applicationName;
    static String versionNumber;
    static int maxUserSessions;

    // Static block executes only once when the class is loaded
    static {
        applicationName = "HireNova";
        versionNumber = "1.0";
        maxUserSessions = 100;
    }

    static void displayConfiguration() {
        System.out.println("APPLICATION CONFIGURATION");
        System.out.println("-------------------------");
        System.out.println("Application Name: " + applicationName);
        System.out.println("Version Number: " + versionNumber);
        System.out.println("Maximum User Sessions: " + maxUserSessions);
    }

    static void checkVersion(String version) {
        if (versionNumber.equals(version)) {
            System.out.println("Version " + version + " is supported.");
        } else {
            System.out.println("Version " + version + " is not supported.");
        }
    }
}

public class ApplicationConfigurationManagement {

    public static void main(String[] args) {

        ApplicationConfiguration.displayConfiguration();

        System.out.println();

        ApplicationConfiguration.checkVersion("1.0");

        ApplicationConfiguration.checkVersion("2.0");
    }
}