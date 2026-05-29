package homework4;

/**
 * @author iajaniashvili
 */
public class EvenOddCounter {
    public static void main (String[] args) {
        int year = 1999;
        int evenCount = 0;
        int oddCount = 0;
        for (int i = 1; i < 99; i++) {
            if( i % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("Even Numbers: " + evenCount);
        System.out.print("Odd Number: " + oddCount);

    }

}
