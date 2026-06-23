package homework10;
/**
 * @author ia janiashvili
 */

package homework10;

import java.lang.reflect.Method;

public class AnnotationDemo {

    @Author(name = "Ia")
    public void firstMethod() {
    }

    @Author(name = "Ia", date = "2026-06-23")
    public void secondMethod() {
    }

    public static void main(String[] args) throws Exception {

        Method method = AnnotationDemo.class.getMethod("firstMethod");

        Author author = method.getAnnotation(Author.class);

        System.out.println(author.name());
    }
}
