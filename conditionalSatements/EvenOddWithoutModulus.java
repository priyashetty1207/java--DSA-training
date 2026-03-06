package com.basics.conditionalSatements;

import java.util.Scanner;

public class EvenOddWithoutModulus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any value:");
        int n = sc.nextInt();
        if((n&1)==0){
            System.out.println(n + " is a even number");
        } else {
            System.out.println(n + " is a odd number");
        }
    }
}
