import java.util.Scanner;
public class exercice1 {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t ;
    System.out.println("donner la temperature");
    t=sc.nextInt();
    if (t<=0){
        System.out.println("glace");}
    else if (t<=100){
        System.out.println("équide");
    }    
    else{
         System.out.println("vapeur");
    }
    Scanner.close();
    }

}