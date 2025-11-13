import java.util.Scanner;

public class exercice1{
    public static int lectureN(Scanner scanner) {
        int a;
        do {
            System.out.print("donner un entier : ");
            a = scanner.nextInt();
        } while (a <= 0);
        return a;
    }

    public static boolean EstPair(int n) {
        return (n % 2 == 0);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 10; i++) {
            int ent= lectureN(sc);
            if (EstPair(ent)) {
                System.out.println(ent + "pair");
            }
        }
        sc.close();
    }
}