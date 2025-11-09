public class PilhaDinamica {
        No topo;

        public void empilhar(char c) {
            No novo = new No(c);
            novo.proximo = topo;
            topo = novo;
        }

        public char desempilhar() {
            if (estaVazia()) {
                return ' ';
            }
            char valor = topo.info;
            topo = topo.proximo;
            return valor;
        }

        public boolean estaVazia() {
            return topo == null;
        }
    }

    




