import java.util.Scanner;
public class day92 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double a = input.nextDouble();
        System.out.println(Math.ceil(a));
        System.out.println(Math.floor(a));
        System.out.println(Math.round(a));
    }
}
