import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        var baseYear = 2025;
        var scanner = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        var name = scanner.nextLine();
        System.out.println("Digite seu ano de nascimento: ");
        var year = scanner.nextInt();
        var age = baseYear - year;
        System.out.println("Olá, " + name + "! Você tem " + age + " anos.");
        scanner.close();
    }

}