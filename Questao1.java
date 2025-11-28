public class Questao1 {
    
    static class No {
        int senha;
        No proximo;
        public No(int senha) { this.senha = senha; }
    }

    static class Fila {
        private No inicio, fim;
        private int qtd;

        public boolean estaVazia() { return inicio == null; }
        
        public int tamanho() { return qtd; }

        public void enfileirar(int senha) {
            No novo = new No(senha);
            if (estaVazia()) { inicio = novo; } 
            else { fim.proximo = novo; }
            fim = novo;
            qtd++;
            System.out.println("Senha " + senha + " entrou na fila.");
        }

        public void desenfileirar() {
            if (estaVazia()) {
                System.out.println("Fila vazia!");
                return;
            }
            System.out.println("Chamando senha: " + inicio.senha);
            inicio = inicio.proximo;
            if (inicio == null) fim = null;
            qtd--;
        }

        public void frente() {
            if (estaVazia()) System.out.println("Ninguém na frente.");
            else System.out.println("Próximo a ser atendido: " + inicio.senha);
        }
    }

    public static void main(String[] args) {
        Fila banco = new Fila();
        banco.enfileirar(101);
        banco.enfileirar(102);
        banco.frente();
        System.out.println("Tamanho: " + banco.tamanho());
        banco.desenfileirar();
        banco.frente();
    }
}