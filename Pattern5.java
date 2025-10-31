package Patterns;

import java.util.Scanner;

class Pattern5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int i=1;
        int x=1;
        while(i<=n){
            int j = 1;
            while(j<=x && i<=n){
                System.out.print(i+" ");
                i++;
                j++;
            }
            x++;
            System.out.println();
        }
        sc.close();
    }
}
