public class Questao4 {

    static class No {
        String linha;
        No ant, prox;
        public No(String l) { this.linha = l; }
    }

    static class ListaDupla {
        private No inicio, fim;

        public void inserirFim(String texto) {
            No novo = new No(texto);
            if (inicio == null) {
                inicio = fim = novo;
            } else {
                fim.prox = novo;
                novo.ant = fim;
                fim = novo;
            }
        }

        public void inserirInicio(String texto) {
            No novo = new No(texto);
            if (inicio == null) {
                inicio = fim = novo;
            } else {
                novo.prox = inicio;
                inicio.ant = novo;
                inicio = novo;
            }
        }


        public void inserirPosicao(String texto, int pos) {
            if (pos <= 0) { inserirInicio(texto); return; }
            
            No novo = new No(texto);
            No atual = inicio;
            int count = 0;

            while (atual != null && count < pos - 1) {
                atual = atual.prox;
                count++;
            }

            if (atual == null || atual == fim) { inserirFim(texto); }
            else {
                novo.prox = atual.prox;
                novo.ant = atual;
                atual.prox.ant = novo;
                atual.prox = novo;
            }
        }

        public void remover(String texto) {
            No atual = inicio;
            while (atual != null) {
                if (atual.linha.equals(texto)) {
                    if (atual == inicio) inicio = atual.prox;
                    if (atual == fim) fim = atual.ant;
                    if (atual.prox != null) atual.prox.ant = atual.ant;
                    if (atual.ant != null) atual.ant.prox = atual.prox;
                    return;
                }
                atual = atual.prox;
            }
        }

        public void exibirFrente() {
            System.out.println("--- Texto (Frente) ---");
            No atual = inicio;
            while (atual != null) {
                System.out.println(atual.linha);
                atual = atual.prox;
            }
        }

        public void exibirTras() {
            System.out.println("--- Texto (Trás) ---");
            No atual = fim;
            while (atual != null) {
                System.out.println(atual.linha);
                atual = atual.ant;
            }
        }
    }

    public static void main(String[] args) {
        ListaDupla editor = new ListaDupla();
        editor.inserirFim("Linha 1: Ola");
        editor.inserirFim("Linha 2: Mundo");
        editor.inserirInicio("Titulo: Meu Codigo");
        editor.inserirPosicao("Linha 1.5: Inserida no meio", 2);
        
        editor.exibirFrente();
        editor.exibirTras();
        
        editor.remover("Linha 1: Ola");
        System.out.println("\nApó remover Linha 1:");
        editor.exibirFrente();
    }
}