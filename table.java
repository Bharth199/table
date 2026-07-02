import java.util.Scanner;
public class Main {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=0;
        for(int i=1;i<=10;i++){
            a=i*n;
            System.out.println(n+" x "+i+" = "+a);
        }
    }
    
}
