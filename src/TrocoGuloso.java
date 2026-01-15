public class TrocoGuloso {

    public static int calcularTroco(int quantia, int[] moedas) {
        int totalMoedas = 0;

        for (int moeda : moedas) {
            int qtd = quantia / moeda;
            totalMoedas += qtd;
            quantia %= moeda;
        }

        return totalMoedas;
    }

    public static void main(String[] args) {
        int quantia = 18;
        int[] moedas = {5, 2, 1};

        int resultado = calcularTroco(quantia, moedas);
        System.out.println("Total de moedas: " + resultado);
    }
}
