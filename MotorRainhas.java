public class MotorRainhas {

    public int[] buscarSolucaoUnica(int dimensao) {
        if (dimensao <= 1) {
            throw new IllegalArgumentException("Dimensão inválida para o tabuleiro.");
        }

        int[] posicoes = new int[dimensao];
        // Inicia o tabuleiro recursivo partindo da linha 0
        boolean sucesso = tentarPosicionar(0, posicoes);

        return sucesso ? posicoes : null;
    }

    private boolean tentarPosicionar(int linhaAtual, int[] estadoTabuleiro) {
        int limite = estadoTabuleiro.length;

        // Condição de parada: todas as linhas foram preenchidas
        if (linhaAtual == limite) {
            return true;
        }

        for (int colunaAtual = 0; colunaAtual < limite; colunaAtual++) {
            if (posicaoLivreDeAtaques(linhaAtual, colunaAtual, estadoTabuleiro)) {
                // Posiciona a rainha
                estadoTabuleiro[linhaAtual] = colunaAtual;

                // Desce na árvore de decisão
                if (tentarPosicionar(linhaAtual + 1, estadoTabuleiro)) {
                    return true;
                }
            }
        }
        return false; // Backtracking ocorre aqui (retorna falso e tenta próxima coluna)
    }

    // Abordagem diferente: em vez de matrizes de booleanos, checa o histórico
    private boolean posicaoLivreDeAtaques(int linha, int coluna, int[] estado) {
        for (int i = 0; i < linha; i++) {
            int colunaAnterior = estado[i];

            // Verifica mesma coluna ou diagonais cruzadas
            if (colunaAnterior == coluna ||
                Math.abs(colunaAnterior - coluna) == Math.abs(i - linha)) {
                return false;
            }
        }
        return true;
    }

    public String desenharGrade(int[] posicoes) {
        int n = posicoes.length;
        StringBuilder sb = new StringBuilder();

        for (int posicaoCol : posicoes) {
            for (int col = 0; col < n; col++) {
                sb.append(col == posicaoCol ? "[Q]" : "[ ]");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public String obterRelatorioComplexidade() {
        return "[Métrica N-Rainhas] Espaço: O(N) | Processamento: O(N!) - Poda da árvore de estados reduz o impacto prático.";
    }
}
