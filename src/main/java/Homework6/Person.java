package Homework6;

/**
 * @author iajaniashvili
 */

public class Person {
    private String name;
    private int age;
    private String email;

    public Person(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public void introduce() {
        System.out.println("გამარჯობა, მე ვარ " + name + ", " + age + " წლის.");
    }

    public static void main(String[] args) {
        Person p1 = new Person("ია", 27, "iako.janiashvili@gmail.com");
        Person p2 = new Person("გიორგი", 30, "gio@gmail.com");

        System.out.println(p1.getName());
        p1.introduce();

        System.out.println(p2.getName());
        p2.introduce();
    }
}
