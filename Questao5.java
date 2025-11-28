public class Questao5 {

    static class Documento {
        String nome;
        int paginas;
        Documento prox;
        
        public Documento(String n, int p) {
            this.nome = n; 
            this.paginas = p;
        }
    }

    static class FilaImpressao {
        Documento inicio, fim;

        public void adicionar(String nome, int paginas) {
            Documento novo = new Documento(nome, paginas);
            if (inicio == null) inicio = novo;
            else fim.prox = novo;
            fim = novo;
            System.out.println("Doc adicionado: " + nome);
        }

        public void processar() {
            if (inicio == null) { System.out.println("Fila vazia."); return; }
            System.out.println("Imprimindo: " + inicio.nome);
            inicio = inicio.prox;
            if (inicio == null) fim = null;
        }

        public void cancelar(String nome) {
            if (inicio == null) return;
            
            if (inicio.nome.equals(nome)) {
                inicio = inicio.prox;
                if (inicio == null) fim = null;
                System.out.println(nome + " cancelado.");
                return;
            }

            Documento atual = inicio;
            while (atual.prox != null) {
                if (atual.prox.nome.equals(nome)) {
                    atual.prox = atual.prox.prox;
                    if (atual.prox == null) fim = atual;
                    System.out.println(nome + " cancelado.");
                    return;
                }
                atual = atual.prox;
            }
            System.out.println("Documento não encontrado.");
        }

        public void mostrarFila() {
            Documento atual = inicio;
            int totalPaginas = 0;
            System.out.println("--- Fila de Impressão ---");
            while (atual != null) {
                System.out.println("- " + atual.nome + " (" + atual.paginas + " pgs)");
                totalPaginas += atual.paginas;
                atual = atual.prox;
            }
            System.out.println("Total de páginas: " + totalPaginas);
        }
    }

    public static void main(String[] args) {
        FilaImpressao imp = new FilaImpressao();
        imp.adicionar("Trabalho.pdf", 10);
        imp.adicionar("Foto.jpg", 1);
        imp.adicionar("Relatorio.docx", 50);
        
        imp.mostrarFila();
        imp.cancelar("Foto.jpg");
        imp.processar(); 
        imp.mostrarFila();
    }
}