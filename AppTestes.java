import java.util.Arrays;
import java.util.List;

public class AppTestes {

    public static void main(String... args) {
        demonstrarDesafioRainhas();
        demonstrarDesafioSomaZero();
        testarCargaPesada();
    }

    private static void demonstrarDesafioRainhas() {
        int tamanhoTabuleiro = 7;
        System.out.printf("--- Iniciando N-Rainhas (N=%d) ---%n", tamanhoTabuleiro);

        MotorRainhas motor = new MotorRainhas();
        int[] resultado = motor.buscarSolucaoUnica(tamanhoTabuleiro);

        if (resultado != null) {
            System.out.println("Disposição válida encontrada: " + Arrays.toString(resultado));
            System.out.println(motor.desenharGrade(resultado));
        } else {
            System.out.println("Falha: Nenhuma disposição válida possível.");
        }
        System.out.println(motor.obterRelatorioComplexidade());
        System.out.println("-----------------------------------\n");
    }

    private static void demonstrarDesafioSomaZero() {
        AnalisadorSoma analisador = new AnalisadorSoma();

        int[][] casosDeTeste = {
            {-7, -3, -2, 5, 8},
            {1, 2, 3, 4, 5, 10},
            {-5, 2, 3, -1, 1}
        };
        String[] nomesCasos = {"Array Original", "Apenas Positivos", "Mistura de Sinais"};

        System.out.println("--- Iniciando Soma de Subconjuntos ---");
        for (int i = 0; i < casosDeTeste.length; i++) {
            avaliarConjunto(nomesCasos[i], casosDeTeste[i], analisador);
        }
        System.out.println(analisador.relatorioDesempenho());
        System.out.println("--------------------------------------\n");
    }

    private static void avaliarConjunto(String rotulo, int[] dados, AnalisadorSoma analisador) {
        System.out.println(rotulo + " -> " + Arrays.toString(dados));

        List<Integer> respostaRapida = analisador.descobrirPrimeiraSomaZero(dados);
        System.out.println(" > Busca Rápida (1 resultado): " +
                           (respostaRapida != null ? respostaRapida : "Vazio"));

        List<List<Integer>> todosResultados = analisador.mapearTodasSomasZero(dados);
        System.out.println(" > Busca Completa (" + todosResultados.size() + " resultados): " + todosResultados);
        System.out.println();
    }

    private static void testarCargaPesada() {
        AnalisadorSoma analisador = new AnalisadorSoma();
        int[] massaDados = analisador.fabricarMassaDeDados(1000, 10000, 42L);

        System.out.println("--- Teste de Estresse ---");
        System.out.println("Volume processado: " + massaDados.length + " elementos.");

        long inicio = System.currentTimeMillis();
        List<Integer> rapida = analisador.descobrirPrimeiraSomaZero(massaDados);
        long fim = System.currentTimeMillis();

        if (rapida != null) {
            System.out.println("Sucesso! Subgrupo encontrado: " + rapida);
        } else {
            System.out.println("Nenhum subgrupo atende ao critério.");
        }
        System.out.printf("Duração do processamento: %d ms%n", (fim - inicio));
    }
}
