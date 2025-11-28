public class Questao6 {

    static class Pagina {
        String url;
        Pagina anterior;
        public Pagina(String u) { this.url = u; }
    }

    static class Historico {
        Pagina topo;

        public void visitar(String url) {
            Pagina nova = new Pagina(url);
            nova.anterior = topo;
            topo = nova;
            System.out.println("Visitando: " + url);
        }

        public void voltar() {
            if (topo == null) {
                System.out.println("Histórico vazio.");
                return;
            }
            System.out.println("Voltando de: " + topo.url);
            topo = topo.anterior;
            mostrarAtual();
        }

        public void mostrarAtual() {
            if (topo == null) System.out.println("Página em branco.");
            else System.out.println("Página Atual: " + topo.url);
        }

        public void exibirHistorico() {
            System.out.println("--- Histórico Completo ---");
            Pagina p = topo;
            while (p != null) {
                System.out.println(p.url);
                p = p.anterior;
            }
        }

        public void limpar() {
            topo = null;
            System.out.println("Histórico limpo.");
        }
    }

    public static void main(String[] args) {
        Historico nav = new Historico();
        nav.visitar("google.com");
        nav.visitar("youtube.com");
        nav.visitar("github.com");
        
        nav.exibirHistorico();
        nav.voltar(); 
        nav.limpar();
        nav.exibirHistorico();
    }
}
