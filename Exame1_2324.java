import java.util.Arrays;
import java.util.StringJoiner;

public class Exame1_2324 {

    /**
     * Calcula o número de ocorrências de um dado elemento numa fila.
     * Este método corresponde à resolução do exercício 2a do exame da 1ª Época de AED 2023/2024.
     *
     * A implementação assume que a classe da fila (p. ex. LinkedQueue) implementa a interface
     * Iterable<E>, permitindo percorrer os seus elementos sem os remover.
     *
     * @param <E> O tipo dos elementos na fila.
     * @param queue A fila na qual procurar o elemento.
     * @param element O elemento a ser contado.
     * @return O número de vezes que o elemento aparece na fila.
     */
    public static <E> int contarOcorrencias(LinkedQueue<E> queue, E element) {
        System.out.println("\n--- A iniciar contagem para o elemento: '" + element + "' ---");
        int contador = 0;
        // Assumindo que a Queue é iterável (Queue<E> extends Iterable<E>)
        for (E item : queue) {
            System.out.println("A verificar o item: '" + item + "'");
            if (item.equals(element)) {
                System.out.println(">> Encontrado! Incrementando contador.");
                contador++;
            }
        }
        System.out.println("--- Contagem finalizada. Total: " + contador + " ---");
        return contador;
    }

    /*
     * Justificação do tempo de execução (Exercício 2b):
     *
     * O tempo de execução do método contarOcorrencias é linear em relação ao número
     * de elementos na fila, o que é representado pela notação O(N), onde N é o
     * número de elementos na fila.
     *
     * A justificação é a seguinte:
     * 1. O método utiliza um ciclo 'for-each' para percorrer todos os elementos da fila, um a um.
     * 2. Para uma fila com N elementos, o ciclo executará N iterações.
     * 3. Dentro de cada iteração, é realizada uma operação de comparação (item.equals(element))
     *    e, potencialmente, um incremento, ambas operações de tempo constante, O(1).
     *
     * Portanto, o custo total é dominado pelo número de iterações do ciclo, resultando
     * numa complexidade temporal de O(N).
     */

    /*
     * Exercício 3a:
     *
     * Na versão apresentada, o número de comparações não depende da ordem inicial
     * dos elementos. Mesmo quando o vetor já está ordenado, o ciclo interior
     * executa (n - 1) + (n - 2) + ... + 1 comparações, ou seja,
     * n(n - 1) / 2 comparações. Por isso, o melhor caso também é Θ(n²).
     */

    /**
     * Ordena um vetor através da variante otimizada do Bubblesort pedida no
     * exercício 3b.
     * Se uma passagem completa não realizar trocas, o vetor já está ordenado e o
     * método termina antecipadamente.
     *
     * @param a o vetor a ordenar
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void sort(Comparable[] a) {
        for (int i = a.length - 2; i > 0; i--) {
            boolean estaOrdenado = true;

            for (int j = 0; j <= i; j++)
                if (Sorter.less(a[j + 1], a[j])) {
                    Sorter.exch(a, j, j + 1);
                    estaOrdenado = false;
                }

            if (estaOrdenado)
                return;
        }
    }

    public static void main(String[] args) {
        // Criar uma fila para o exemplo.
        // A classe LinkedQueue precisa de implementar Iterable<E> para isto funcionar.
        LinkedQueue<String> filaDeNomes = new LinkedQueue<>();

        // Adicionar elementos à fila
        filaDeNomes.enqueue("Ana");
        filaDeNomes.enqueue("Bruno");
        filaDeNomes.enqueue("Carla");
        filaDeNomes.enqueue("Ana");
        filaDeNomes.enqueue("Daniel");
        filaDeNomes.enqueue("Ana");

        // Imprimir o estado inicial da fila
        StringJoiner sj = new StringJoiner(", ", "[", "]");
        for(String nome : filaDeNomes) {
            sj.add(nome);
        }
        System.out.println("Fila atual: " + sj.toString());

        // Elemento que queremos contar
        String nomeAContar = "Ana";

        // Chamar o método e imprimir o resultado
        int ocorrencias = contarOcorrencias(filaDeNomes, nomeAContar);
        System.out.println("\nO nome '" + nomeAContar + "' aparece " + ocorrencias + " vezes na fila.");

        // Teste do exercício 3
        Integer[] numeros = { 5, 1, 4, 2, 8 };
        System.out.println("\nVetor antes da ordenação: " + Arrays.toString(numeros));
        sort(numeros);
        System.out.println("Vetor depois da ordenação: " + Arrays.toString(numeros));
    }
}
