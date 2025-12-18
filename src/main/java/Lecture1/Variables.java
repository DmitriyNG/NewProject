package Lecture1;

public class Variables {

    byte b = 10;
    short sh = 11;
    int i = 1_111_222;
    long l = 123_123_132L;
    double d = 1.1;
    float f = 1.0f;
    char c = 'a'; //символьный
    boolean flag = true;

    public static void main(String[] args) {
        User user = new User();
        user.name = "John";
        user.age = 18;
        user.sayHi();
        String string = "Строка";
    }
}

class User {
    String name;
    int age;

    public void sayHi() {
        System.out.println("Hi!");
    }

}