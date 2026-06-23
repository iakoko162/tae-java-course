package homework9;

/**
 * @author iajaniashvili
 */
import java.util.ArrayList;

import java.util.HashMap;

import java.util.List;

import java.util.Map;

public class StudentGrades {


    private static final Map<String, List<Integer>> students = new HashMap<>();

    public static double averageFor(String name) {

        List<Integer> grades = students.get(name);

        int sum = 0;

        for (int grade : grades) {

            sum += grade;

        }

        return (double) sum / grades.size();

    }

    public static void main(String[] args) {

        students.put("Anna", List.of(85, 92, 78, 90));

        students.put("Beka", List.of(70, 65, 80, 75));

        students.put("Cika", List.of(95, 98, 92, 100));

        for (String name : students.keySet()) {

            System.out.println(name + ": " + students.get(name)

                    + " avg=" + averageFor(name));

        }

    }

}
