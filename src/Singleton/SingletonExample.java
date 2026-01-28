package Singleton;

public class SingletonExample {

    public static void main(String[] args) {
        SingletonClass singleton1 = SingletonClass.getInstance();
        singleton1.showMessage();

        SingletonClass singleton2 = SingletonClass.getInstance();
        singleton2.showMessage();

        // To show that both singleton1 and singleton2 refer to the same instance
        System.out.println(singleton1 == singleton2);
    }

}
