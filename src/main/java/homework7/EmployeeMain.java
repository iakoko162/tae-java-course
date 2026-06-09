package homework7;

public class EmployeeMain {

    public static void main(String[] args) {

        Employee[] team = {
                new FullTime("Anna", 5000),
                new PartTime("Beka", 25, 80)
        };

        for (Employee e : team) {
            e.printInfo();
            System.out.println(e.calculateSalary());
        }
    }
}
