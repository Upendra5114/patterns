package Patterns;

import java.util.Scanner;

class Pattern2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        for(int i= 1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(j<n-i+1){
                    System.out.print(" ");
                }
                else
                    System.out.print(i+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
