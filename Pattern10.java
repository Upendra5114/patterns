package Patterns;

import java.util.Scanner;

public class Pattern10{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int lo=1;
        int ro= 2*n - 1;
        int le = lo+1;
        int re = ro -1;
        for(int i= 1;i<=n*2-1;i++){
            for(int j=1;j<=n*2-1;j++){
                if(i%2==1){
                    if(j==1 || j==n*2-1){
                        System.out.print("*");
                    }
                    else if(j==lo || j==ro){
                      System.out.print("*");
                    }
                    else{
                        System.out.print(" ");
                    }
                    if(j==n*2-1){
                      lo+=2;
                      ro-=2;
                    }
                }
                else{
                    if(j==2 || j==n*2-2){
                      System.out.print("*");
                    }
                    else if(j==le || j==re){
                      System.out.print("*");
                    }
                    else{
                      System.out.print(" ");
                    }
                    if(j==n*2-1){
                      le+=2;
                      re-=2;
                    }
                }
            }
            System.out.println();
        }
        sc.close();
    }
}