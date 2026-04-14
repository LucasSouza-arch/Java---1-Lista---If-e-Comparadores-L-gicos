package Lista3_Se;

import java.util.Scanner;

public class exer5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int idade;
        System.out.println("Escreva a sua idade");
        idade= sc.nextInt();
        if (idade>=16){
            System.out.println("Você ja pode votar");}
        else {
            System.out.println("Você ainda nao pode votar");}
    }
}
