package homework7;

public class BookMain {
    public static void main(String[] args) {

        Book book1 = new Book("Java");
        Book book2 = new Book("Java", "Bloch");
        Book book3 = new Book("Java", "Bloch", 2018);

        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);
    }
}
