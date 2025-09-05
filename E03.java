import java.util.Scanner;

public class E03
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escreva a primeira nota: ");
        double notaUm = scanner.nextDouble();
        System.out.println("Escreva a segunda nota: ");
        double notaDois = scanner.nextDouble();
        System.out.println("Escreva a terceira nota: ");
        double notaTres = scanner.nextDouble();
        System.out.println("Escreva a quarta nota: ");
        double notaQuatro = scanner.nextDouble();

        
        double media = (notaUm+notaDois+notaTres+notaQuatro)/4;
       
        
        System.out.println("A média é " + media);

    }
}