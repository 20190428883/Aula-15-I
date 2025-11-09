public class Padronizacao {
    public boolean correspondem(char a, char b) {
        return (a == '(' && b == ')') || (a == '[' && b == ']') || (a == '{' && b == '}');
    }

    public boolean verificaExpressao(String expr) {
        PilhaDinamica p = new PilhaDinamica();

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                p.empilhar(c);
            } 
            else if (c == ')' || c == ']' || c == '}') {
                if (p.estaVazia()) {
                    return false;
                }
                char topo = p.desempilhar();
                if (!correspondem(topo, c)) {
                    return false;
                }
            }
        }
        return p.estaVazia();
    }
}

