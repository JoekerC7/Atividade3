package com.JoekerC7.app;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.println("Menu de opções:");
        System.out.println("1. Somar dois números.");
        System.out.println("2. Subtrair dois números");
        System.out.println("3. Multiplicar dois números");
        System.out.println("4. Dividir dois números");
        System.out.println("5. Raiz quadrada de um número");
        System.out.print("Digite a opção desejada: ");

        int opcao = scanner.nextInt();

        
        switch (opcao) {
            case 1: 
                System.out.print("Digite o primeiro número: ");
                double num1 = scanner.nextDouble();
                System.out.print("Digite o segundo número: ");
                double num2 = scanner.nextDouble();
                System.out.println("Resultado da soma: " + (num1 + num2));
                break;

            case 2: 
                System.out.print("Digite o primeiro número: ");
                num1 = scanner.nextDouble();
                System.out.print("Digite o segundo número: ");
                num2 = scanner.nextDouble();
                System.out.println("Resultado da subtração: " + (num1 - num2));
                break;

            case 3: 
                System.out.print("Digite o primeiro número: ");
                num1 = scanner.nextDouble();
                System.out.print("Digite o segundo número: ");
                num2 = scanner.nextDouble();
                System.out.println("Resultado da multiplicação: " + (num1 * num2));
                break;

            case 4: 
                System.out.print("Digite o primeiro número: ");
                num1 = scanner.nextDouble();
                System.out.print("Digite o segundo número: ");
                num2 = scanner.nextDouble();
                if (num2 == 0) {
                    System.out.println("Erro: Não é possível dividir por zero!");
                } else {
                    System.out.println("Resultado da divisão: " + (num1 / num2));
                }
                break;

            case 5: 
                System.out.print("Digite o número: ");
                double numero = scanner.nextDouble();
                if (numero < 0) {
                    System.out.println("Erro: Não é possível calcular raiz quadrada de número negativo!");
                } else {
                    System.out.println("Raiz quadrada: " + Math.sqrt(numero));
                }
                break;

            default:
                System.out.println("Opção inválida! Tente novamente.");
                break;
        }

        scanner.close();
    }
}