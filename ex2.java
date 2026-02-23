public class ex2 {

    public static void main(String[] args) 
    {

        int[] vetor = {7, 3, 9, 2, 5, 8};
        int menor = menorValor(vetor, vetor.length, vetor[vetor.length - 1]);

        System.out.println("Menor valor do vetor: " + menor);
    }

    public static int menorValor(int[] vetor, int tamanho, int menorAtual) {

        /*
         * CONDIÇÃO DE PARADA:
         * A recursão termina quando o tamanho for igual a 0.
         * Retorna o menor valor encontrado (menorAtual).
         */
    	
        if (tamanho == 0) 
        {
            return menorAtual;
        }

        /*
         * RELAÇÃO DE CHAMADA:
         * - Compara o elemento da posição (tamanho - 1) com o menorAtual.
         * - Se for menor, atualiza o menorAtual.
         * - Chama novamente a função diminuindo o tamanho do vetor (tamanho - 1),
         */

        if (vetor[tamanho - 1] < menorAtual) 
        {
            menorAtual = vetor[tamanho - 1];
        }

        return menorValor(vetor, tamanho - 1, menorAtual);
    }
}