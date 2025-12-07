import java.util.Scanner;

public class Contador {
    public static  void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Digite o valor inicial da contagem: ");
            int inicial = sc.nextInt();
            System.out.println("Digite o valor limite para a contagem: ");
            int limite = sc.nextInt();
            OperacaoContar contando = new OperacaoContar();
            contando.contar(inicial, limite);
        }catch(InputMismatchException e) {
            System.out.println("Por favor, digite somente números inteiros");
        }


    }


}
