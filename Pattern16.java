package Patterns;
import java.util.Scanner;

public class Pattern16 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        for(int i=n;i>0;i--){
            for(int j=i;j>0;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int x=2;x<=n;x++){
            for(int y=1;y<=x;y++){
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}
