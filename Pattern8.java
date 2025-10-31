package Patterns;

import java.util.Scanner;

class Pattern8{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int x=1;
        
        for(int i=0;i<n;i++){
            for(int j=0;j<x;j++){
                System.out.print(" ");
            }
            for(int j=0;j<4;j++){
                System.out.print("* ");
            }
            x++;
            System.out.println();
        }
        sc.close();
    }
}
