package Lista3_Se;

import java.util.Scanner;

public class exer2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double preco,conta;
        System.out.println("digite um preço");
        preco = sc.nextInt();
        double result=preco;
        double result2;
        if (preco <100 ){
            conta=preco* 0.10;
            result2=preco-conta;
            System.out.println("o preço e "+preco+"R$");
            System.out.println("o desconto foi de " +conta+"R$");
        System.out.println("o preço com desconto foi de "+result2+"R$");}
        else{ System.out.println("o preço mantera o mesmo");
        }

    }
}
