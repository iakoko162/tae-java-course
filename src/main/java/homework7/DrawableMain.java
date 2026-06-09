package homework7;

/**
 * @author iajaniashvili
 */

public class DrawableMain {

    public static void main(String[] args) {

        Drawable[] drawables = {
                new Square(),
                new Triangle(),
                new Star()
        };

        for (Drawable drawable : drawables) {
            drawable.draw();
        }
    }
}