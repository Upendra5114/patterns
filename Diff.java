package Patterns;

import java.util.Scanner;

class Diff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int size = n*2-1;
        for(int i=size;i>size/2;i--){
            int x=1;
            for(int j=size;j>0;j--){
                if(i>j && i>x){
                    System.out.print((i-n+1)+" ");
                }
                else{
                    if(j>x){
                        System.out.print((j-n+1)+" ");
                    }
                    else{
                        System.out.print((x-n+1)+" ");
                    }
                }
                x++;
            }
            System.out.println();
        }
        for(int i=(size/2)+2;i<size+1;i++){
            int x=1;
            for(int j=size;j>0;j--){
                if(i>j && i>x){
                    System.out.print((i-n+1)+" ");
                }
                else{
                    if(j>x){
                        System.out.print((j-n+1)+" ");
                    }
                    else{
                        System.out.print((x-n+1)+" ");
                    }
                }
                x++;
            }
            System.out.println();
        }
        sc.close();
    }
}
