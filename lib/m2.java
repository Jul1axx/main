public class m2 {
    public static void main(String[] args) {
        int a = 67; int b = 1103; int c = 777;
        int largest;

        if (a > b && a > c) {
            largest = a;
        } else if (b > a && b > c) {
            largest = b;
        } else {
            largest = c;

        }
        System.out.println("The largest number is: " + largest);
    }
}
