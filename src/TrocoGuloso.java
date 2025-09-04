import java.util.ArrayList;
import java.util.List;

public class TrocoGuloso {

    public static List<Integer> darTroco(int valor, int[] moedas) {
        List<Integer> resultado = new ArrayList<>();

        for (int i = 0; i < moedas.length; i++) {
            while (valor >= moedas[i]) {
                valor -= moedas[i];   
                resultado.add(moedas[i]); 
            }
        }

        return resultado;
    }

    public static void main(String[] args) {
        int[] moedas = {25, 10, 5, 1}; 
        int valor = 37;   

        List<Integer> troco = darTroco(valor, moedas);

        System.out.println("Troco para " + valor + ": " + troco);
        System.out.println("Número de moedas usadas: " + troco.size());
    }
}