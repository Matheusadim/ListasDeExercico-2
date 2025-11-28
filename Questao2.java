import java.util.Scanner;

public class Questao2 {

    static class No {
        int dado;
        No anterior;
        public No(int dado) { this.dado = dado; }
    }

    static class Pilha {
        private No topo;

        public void empilhar(int elemento) {
            No novo = new No(elemento);
            novo.anterior = topo;
            topo = novo;
        }

        public int desempilhar() {
            if (estaVazia()) return -1;
            int valor = topo.dado;
            topo = topo.anterior;
            return valor;
        }

        public boolean estaVazia() { return topo == null; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pilha pilha = new Pilha();
        
        System.out.print("Digite um número decimal positivo: ");
        int n = sc.nextInt();
        int original = n;

        
        while (n > 0) {
            pilha.empilhar(n % 2);
            n = n / 2;
        }

        System.out.print("Binário de " + original + ": ");
        while (!pilha.estaVazia()) {
            System.out.print(pilha.desempilhar());
        }
        System.out.println();
        sc.close();
    }
}