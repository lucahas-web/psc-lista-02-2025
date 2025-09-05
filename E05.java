import java.util.Scanner;

public class E05
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o custo de uma viagem para a Alemanha: ");
        float precoUm = scanner.nextFloat();
        System.out.println("Escreva quantas pessoas irão para a Alemanha: ");
        int numUm = scanner.nextInt();
        System.out.println("Digite o custo de uma viagem para a Portugal: ");
        float precoDois = scanner.nextFloat();
        System.out.println("Escreva quantas pessoas irão para a Portugal: ");
        int numDois = scanner.nextInt();
        System.out.println("Digite o custo de uma viagem para a Itália: ");
        float precoTres = scanner.nextFloat();
        System.out.println("Escreva quantas pessoas irão para a Itália: ");
        int numTres = scanner.nextInt();
        
        float total = (precoUm * numUm)+(precoDois * numDois)+(precoTres * numTres);
       
        
        System.out.println("O valor total será " + total);
        }  

        
}        