package Lista3_Se;

import java.util.Scanner;

public class exer3 {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Coloque a temperatura:");
        double temp = sc.nextDouble();
        if (temp < (double)40.0F) {
            System.out.println("Temperatura dentro dos limites normais");
        } else {
            System.out.println("Temperatura extremamente alta");
        }

    }
}

