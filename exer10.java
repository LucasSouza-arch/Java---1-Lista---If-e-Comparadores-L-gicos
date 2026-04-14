package Lista3_Se;

import java.util.Scanner;

public class exer10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num1,num2;
        System.out.println("Escreva dois numeros");
        num1=sc.nextInt();
        num2=sc.nextInt();
        if (num1==num2){
            System.out.println("Os números são iguais");}
        else System.out.println("Os números não são iguais");
    }
}
