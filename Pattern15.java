package Patterns;

import java.util.Scanner;

class Pattern15{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        for(int i=n;i>=1;i--){
            for(int j=n;j>=1;j--){
                if(j>i)
                    System.out.print("  ");
                else
                    System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}