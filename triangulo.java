import java.util.Scanner;

public class triangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o lado A: ");
        double A = sc.nextDouble();

        System.out.print("Digite o lado B: ");
        double B = sc.nextDouble();

        System.out.print("Digite o lado C: ");
        double C = sc.nextDouble();

        // Verifica se é um triângulo válido
        if (A + B > C && A + C > B && B + C > A) {

            if (A == B && B == C) {
                System.out.println("Triângulo Equilátero");
            } else if (A == B || A == C || B == C) {
                System.out.println("Triângulo Isósceles");
            } else {
                System.out.println("Triângulo Escaleno");
            }

        } else {
            System.out.println("Os valores não formam um triângulo válido.");
        }

        sc.close();
    }
}
