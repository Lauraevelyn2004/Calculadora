
package Calculadora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calc calc = new Calc();
        int option;

        do {
            System.out.println("\n=== MENU DA CALCULADORA ===");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Divisão");
            System.out.println("4 - Multiplicação");
            System.out.println("5 - Resto da Divisão");
            System.out.println("6 - Fatorial");
            System.out.println("7 - Decimal para Binário");
            System.out.println("8 - Decimal para Hexadecimal");
            System.out.println("9 - N + X%");
            System.out.println("10 - N - X%");
            System.out.println("11 - X% de N");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            option = sc.nextInt();

            switch (option) {
                case 1 -> {
                    System.out.print("Digite o primeiro número: ");
                    double a = sc.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    double b = sc.nextDouble();
                    System.out.println("Resultado: " + calc.sum(a, b));
                }
                case 2 -> {
                    System.out.print("Digite o primeiro número: ");
                    double a = sc.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    double b = sc.nextDouble();
                    System.out.println("Resultado: " + calc.subtract(a, b));
                }
                case 3 -> {
                    System.out.print("Digite o primeiro número: ");
                    double a = sc.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    double b = sc.nextDouble();
                    try {
                        System.out.println("Resultado: " + calc.divide(a, b));
                    } catch (ArithmeticException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                }
                case 4 -> {
                    System.out.print("Digite o primeiro número: ");
                    double a = sc.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    double b = sc.nextDouble();
                    System.out.println("Resultado: " + calc.multiply(a, b));
                }
                case 5 -> {
                    System.out.print("Digite o primeiro número: ");
                    int a = sc.nextInt();
                    System.out.print("Digite o segundo número: ");
                    int b = sc.nextInt();
                    System.out.println("Resultado: " + calc.mod(a, b));
                }
                case 6 -> {
                    System.out.print("Digite o número: ");
                    int n = sc.nextInt();
                    System.out.println("Resultado: " + calc.factorial(n));
                }
                case 7 -> {
                    System.out.print("Digite o número: ");
                    int n = sc.nextInt();
                    System.out.println("Resultado: " + calc.decimalToBinary(n));
                }
                case 8 -> {
                    System.out.print("Digite o número: ");
                    int n = sc.nextInt();
                    System.out.println("Resultado: " + calc.decimalToHex(n));
                }
                case 9 -> {
                    System.out.print("Digite o valor de N: ");
                    double n = sc.nextDouble();
                    System.out.print("Digite o valor de X (percentual): ");
                    double x = sc.nextDouble();
                    System.out.println("Resultado: " + calc.addPercent(n, x));
                }
                case 10 -> {
                    System.out.print("Digite o valor de N: ");
                    double n = sc.nextDouble();
                    System.out.print("Digite o valor de X (percentual): ");
                    double x = sc.nextDouble();
                    System.out.println("Resultado: " + calc.subtractPercent(n, x));
                }
                case 11 -> {
                    System.out.print("Digite o valor de N: ");
                    double n = sc.nextDouble();
                    System.out.print("Digite o valor de X (percentual): ");
                    double x = sc.nextDouble();
                    System.out.println("Resultado: " + calc.percentOf(n, x));
                }
                case 0 -> {
                    calc.showHistory();
                    System.out.println("Saindo...");
                }
                default -> System.out.println("Opção inválida!");
            }
        } while (option != 0);

        sc.close();
    }
}
