package Patterns;

import java.util.Scanner;

class Pattern7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            int flag = 0;
            for(int j=1;j<=i+3;j++){
                if(j>n-i && flag==0){
                    for(int x=i;x>=1;x--){
                        System.out.print(x+" ");
                    }
                    for(int y=2;y<=i;y++){
                        System.out.print(y+" ");
                    }
                    flag=1;
                }
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
        sc.close();
    }
}
