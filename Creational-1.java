//Creational-Singleton pattern

//Use Case: A Logger utility that ensures only one logging instance exists throughout the EdTech platform

class Logger {
    private static Logger instance;
    private Logger() {} // private constructor

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}

public class SingletonDemo {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("User Alice joined the class.");
        logger2.log("Assignment uploaded by Bob.");

        System.out.println("Are both loggers same? " + (logger1 == logger2));
    }
}
