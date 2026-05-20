import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class AnalisadorSoma {

    public List<Integer> descobrirPrimeiraSomaZero(int[] vetor) {
        LinkedList<Integer> subconjuntoEmFormacao = new LinkedList<>();

        // Navega no vetor do último elemento para o primeiro
        if (retrocederAteSolucao(vetor.length - 1, vetor, 0, subconjuntoEmFormacao)) {
            return new ArrayList<>(subconjuntoEmFormacao);
        }
        return null;
    }

    private boolean retrocederAteSolucao(int ponteiro, int[] vetor, int acumulador, LinkedList<Integer> caminho) {
        if (!caminho.isEmpty() && acumulador == 0) {
            return true; // Encontrou
        }
        if (ponteiro < 0) {
            return false; // Fim do array
        }

        // Ramificação 1: Aceitar o número no subconjunto
        caminho.addFirst(vetor[ponteiro]);
        if (retrocederAteSolucao(ponteiro - 1, vetor, acumulador + vetor[ponteiro], caminho)) {
            return true;
        }

        // Backtracking: Desfaz a escolha
        caminho.removeFirst();

        // Ramificação 2: Ignorar o número
        return retrocederAteSolucao(ponteiro - 1, vetor, acumulador, caminho);
    }

    public List<List<Integer>> mapearTodasSomasZero(int[] vetor) {
        List<List<Integer>> agregador = new ArrayList<>();
        exploracaoCompleta(vetor.length - 1, vetor, 0, new LinkedList<>(), agregador);
        return agregador;
    }

    private void exploracaoCompleta(int ponteiro, int[] vetor, int acumulador, LinkedList<Integer> caminho, List<List<Integer>> agregador) {
        if (ponteiro < 0) {
            if (!caminho.isEmpty() && acumulador == 0) {
                agregador.add(new ArrayList<>(caminho));
            }
            return;
        }

        // Escolha A: Incluir
        caminho.addFirst(vetor[ponteiro]);
        exploracaoCompleta(ponteiro - 1, vetor, acumulador + vetor[ponteiro], caminho, agregador);
        caminho.removeFirst(); // Backtrack

        // Escolha B: Pular
        exploracaoCompleta(ponteiro - 1, vetor, acumulador, caminho, agregador);
    }

    public int[] fabricarMassaDeDados(int capacidade, int tetoValor, long semente) {
        if (capacidade < 50 || capacidade > 1000 || tetoValor < 1) {
            throw new IllegalArgumentException("Parâmetros fora da especificação segura.");
        }

        Random gerador = new Random(semente);
        int[] massa = new int[capacidade];

        // Garante a existência de pelo menos uma resolução
        int curinga = gerador.nextInt(tetoValor) + 1;
        massa[capacidade - 1] = curinga;
        massa[capacidade - 2] = -curinga;

        for (int i = 0; i < capacidade - 2; i++) {
            int modulo = gerador.nextInt(tetoValor) + 1;
            massa[i] = gerador.nextBoolean() ? modulo : -modulo;
        }

        return massa;
    }

    public String relatorioDesempenho() {
        return "[Métricas Subset Sum]\n" +
               " - Retorno Rápido: O(2^N) máximo, mas frequentemente interrompido cedo.\n" +
               " - Busca Exhaustiva: O(2^N) rígido.\n" +
               " - Consumo de Memória: O(N) para a call stack da recursão.";
    }
}
