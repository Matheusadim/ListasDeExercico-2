public class Questao7 {

    static class Carta {
        String nome;
        Carta ant, prox;
        public Carta(String n) { this.nome = n; }
    }

    static class Deque {
        Carta inicio, fim;

        public boolean estaVazio() { return inicio == null; }

        public void inserirInicio(String nome) {
            Carta nova = new Carta(nome);
            if (estaVazio()) { inicio = fim = nova; }
            else {
                nova.prox = inicio;
                inicio.ant = nova;
                inicio = nova;
            }
        }

        public void inserirFim(String nome) {
            Carta nova = new Carta(nome);
            if (estaVazio()) { inicio = fim = nova; }
            else {
                fim.prox = nova;
                nova.ant = fim;
                fim = nova;
            }
        }

        public void removerInicio() {
            if (estaVazio()) return;
            System.out.println("Removeu do início: " + inicio.nome);
            inicio = inicio.prox;
            if (inicio == null) fim = null;
            else inicio.ant = null;
        }

        public void removerFim() {
            if (estaVazio()) return;
            System.out.println("Removeu do fim: " + fim.nome);
            fim = fim.ant;
            if (fim == null) inicio = null;
            else fim.prox = null;
        }

        public void frente() {
            if (!estaVazio()) System.out.println("Carta Frente: " + inicio.nome);
        }

        public void tras() {
            if (!estaVazio()) System.out.println("Carta Trás: " + fim.nome);
        }

       
        public void inverter() {
            Carta atual = inicio;
            Carta temp = null;
            fim = inicio; 
            
            while (atual != null) {
                temp = atual.ant;
                atual.ant = atual.prox;
                atual.prox = temp;
                inicio = atual;
                atual = atual.ant; 
            }
            System.out.println("Baralho invertido/embaralhado!");
        }

        public void mostrarDeque() {
            Carta atual = inicio;
            System.out.print("Baralho: ");
            while (atual != null) {
                System.out.print("[" + atual.nome + "] ");
                atual = atual.prox;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Deque baralho = new Deque();
        baralho.inserirInicio("Ás de Espadas");
        baralho.inserirFim("Rei de Copas");
        baralho.inserirFim("Dama de Ouros");
        
        baralho.mostrarDeque();
        baralho.frente();
        baralho.tras();
        
        baralho.inverter();
        baralho.mostrarDeque();
        
        baralho.removerInicio();
        baralho.inserirFim("Coringa");
        baralho.mostrarDeque();
    }
}