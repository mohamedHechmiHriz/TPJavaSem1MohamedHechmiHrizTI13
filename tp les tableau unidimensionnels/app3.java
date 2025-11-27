import java.util.Scanner;
import java.util.ArrayList;
public class app3 {
    static Scanner sc = new Scanner(System.in);

    public static int lectur_N(){
        int n;
        do{
            System.err.println("donner n>0");
            n = sc.nextInt();
        } while (n <= 0);
        return n;
    }

    static void remplire_T(ArrayList<Integer> T, int n){
        System.err.println("donner " + n + " element(s)");
        for(int i = 0; i < n; i++){
            int val;
            do{
                System.err.println("t[" + i + "]=");
                val = sc.nextInt();
            } while (val <= 0);
            T.add(val);
        }
    }

    public static ArrayList<Integer> T_pair(ArrayList<Integer> T){
        ArrayList<Integer> T_pair = new ArrayList<>();
        for(int i = 0; i < T.size(); i++){
            if (T.get(i) % 2 == 0){
                T_pair.add(T.get(i));
            }
        }
        return T_pair;
    }

    public static void main(String[] args){
        int n = lectur_N();
        ArrayList<Integer> T = new ArrayList<>();
        remplire_T(T, n);
        ArrayList<Integer> pairs = T_pair(T);
        System.out.println("Even elements: " + pairs);
    }
}

