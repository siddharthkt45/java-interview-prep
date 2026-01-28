package Singleton;

public class SingletonClass {

    // Private static instance of the class
    private static SingletonClass instance;

    private SingletonClass() {
        // Optional: Add any initialization logic here
    }

    // public static method to get the single instance
    public static synchronized SingletonClass getInstance() {
        if (instance == null) {
            instance = new SingletonClass();
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("Hello from the Singleton instance!");
    }

}
