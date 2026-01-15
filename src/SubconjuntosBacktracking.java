import java.util.ArrayList;
import java.util.List;

public class SubconjuntosBacktracking {

    public static void gerarSubconjuntos(int[] S, int n) {
        backtrack(S, n, 0, new ArrayList<>());
    }

    private static void backtrack(int[] S, int n, int indice, List<Integer> atual) {
        if (atual.size() == n) {
            System.out.println(atual);
            return;
        }

        for (int i = indice; i < S.length; i++) {
            atual.add(S[i]);          // escolha
            backtrack(S, n, i + 1, atual); // explora
            atual.remove(atual.size() - 1); // desfaz escolha
        }
    }

    public static void main(String[] args) {
        int[] S = {1, 2, 3};
        int n = 2;
        gerarSubconjuntos(S, n);
    }
}

