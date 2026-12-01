package application;


import entities.Calculadora;
import exceptions.DivisaoPorZeroException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Calculadora");

        while (true){

            System.out.println();
            System.out.println("Escolha uma opção:");
            System.out.println(" 1- somar");
            System.out.println(" 2- Subtrair");
            System.out.println(" 3- Multiplicar");
            System.out.println(" 4- Dividir ");
            System.out.println(" 5- Sair " );
            System.out.println();
            System.out.print("Opção desejada: ");

            try {

                int resposta = sc.nextInt();
                sc.nextLine();


                if(resposta == 5){
                    break;
                }

                System.out.println();
                System.out.print("Primeiro numero: ");
                double num=sc.nextDouble();
                System.out.print("Segundo número: ");
                double num2= sc.nextDouble();
                sc.nextLine();

                System.out.println();

                switch (resposta) {

                    case 1:

                        System.out.println(Calculadora.soma(num,num2));
                        break;

                    case 2:

                        System.out.println(Calculadora.subtracao(num,num2));
                        break;

                    case 3:

                        System.out.println(Calculadora.multiplicar(num,num2));
                        break;

                    case 4:

                        System.out.println(Calculadora.divisao(num,num2));
                        break;

                    default:
                        System.out.println("Opção inválida.");

                }


            }catch (InputMismatchException e ){
                System.out.println("Erro: digite apenas números.");
                sc.nextLine();
                continue;
            }catch (DivisaoPorZeroException e ){
                System.out.println(e.getMessage());
            }

        }

        sc.close();
    }
}