import java.util.ArrayList;
import java.util.List;

public class SubconjuntosSimples {

    public static void main(String[] args) {
        int[] S = {1, 2, 3, 4}; 
        int n = 2;             

        List<List<Integer>> resultado = new ArrayList<>();
        gerarSubconjuntos(S, n, 0, new ArrayList<>(), resultado);

        System.out.println("Subconjuntos de tamanho " + n + ":");
        for (List<Integer> subconjunto : resultado) {
            System.out.println(subconjunto);
        }
    }

    public static void gerarSubconjuntos(int[] S, int n, int indice,
                                         List<Integer> atual,
                                         List<List<Integer>> resultado) {

        if (atual.size() == n) {
            resultado.add(new ArrayList<>(atual));
            return;
        }

        if (indice == S.length) {
            return;
        }

        atual.add(S[indice]);
        gerarSubconjuntos(S, n, indice + 1, atual, resultado);

        atual.remove(atual.size() - 1);
        gerarSubconjuntos(S, n, indice + 1, atual, resultado);
    }
}
