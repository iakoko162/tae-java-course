package homework5;

/**
 * @author iajaniashvili
 */

public class GradeCalculator {
    public static String getGrade(int score) {

        if (score < 0 || score > 100) {
            return "Invalid";
        } else if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        }

        return "F";
    }

    public static void main(String[] args) {

        System.out.println(getGrade(14));
        System.out.println(getGrade(99));
        System.out.println(getGrade(-5));
    }
}
