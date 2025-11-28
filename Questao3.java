import java.util.Scanner;

public class Questao3 {

    public static int somaDigitos(int n) {
       
        if (n == 0) {
            return 0;
        }
        
        return (n % 10) + somaDigitos(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();
        
        System.out.println("Soma dos dígitos: " + somaDigitos(n));
        sc.close();
    }
}