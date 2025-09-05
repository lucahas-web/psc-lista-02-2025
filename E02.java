import java.util.Scanner;

public class E02
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escreva um número: ");
        int numUm = scanner.nextInt();
        System.out.println("Escreva um número: ");
        int numDois = scanner.nextInt();

        
        int soma = numUm + numDois;
        int sub = numUm - numDois;
        int mult = numUm * numDois;
        
        System.out.println("A soma é " + soma);
        System.out.println("A subtração é " + sub);
        System.out.println("A multiplicação é " + mult);
    }
}