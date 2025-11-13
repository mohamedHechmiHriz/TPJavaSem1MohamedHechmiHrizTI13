
public class 26_09_2025 {
    public static void main (string[]args){
        scanner sc = new scanner(system.in);
        float n1,n2,n3,c1,c2,c3,moy,s;
        system.out.println("donner le note et le coeffetion");
        n1=sc.nextFloat();
        n2=sc.nextFloat();
        n3=sc.nextFloat();
        c1=sc.nextFloat();
        c2=sc.nextFloat();
        c3=sc.nextFloat();
        s=c1+c2+c3;
        moy=(n1*c1+n2*c2+n3*c3)/ s;
        if(moy>=10){
        system.out.println("felecitation");
        }
        else{
            system.out.println("refusé");
        }
        sc.close();
    }
}
