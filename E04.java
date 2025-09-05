import java.util.Scanner;

public class E04
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o preço da gasolina por litro: ");
        float preco = scanner.nextFloat();
        System.out.println("Digite quantos litros deseja abastecer: ");
        float litro = scanner.nextFloat();
        
        float total = preco * litro;
       
        
        System.out.println("Você deverá pagar " + total +" reais.");
        }  

        
}        