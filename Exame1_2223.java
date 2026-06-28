import java.util.Arrays;
import java.util.Objects;

/**
 * Resolução dos três primeiros exercícios do exame de AED 2022/2023,
 * 1.ª época, realizado em 1 de junho de 2023.
 */
public class Exame1_2223 {

    /**
     * Converte uma sequência não vazia de algarismos no inteiro que representa.
     *
     * @param algarismos sequência não vazia contendo apenas algarismos
     * @return o número inteiro representado pela sequência
     */
    public static int converter(char[] algarismos) {
        return converter(algarismos, 0, 0);
    }

    /**
     * Converte recursivamente os algarismos a partir de uma dada posição.
     *
     * @param algarismos sequência de algarismos
     * @param pos posição do próximo algarismo
     * @param resultado número construído até à posição atual
     * @return o número representado pela sequência
     */
    private static int converter(char[] algarismos, int pos, int resultado) {
        if (pos == algarismos.length) {
            return resultado;
        }

        int algarismo = algarismos[pos] - '0';
        return converter(algarismos, pos + 1, resultado * 10 + algarismo);
    }

    /**
     * Verifica se uma fila contém um dado elemento. Após a execução, os elementos
     * permanecem na mesma ordem na fila.
     *
     * @param <E> tipo dos elementos
     * @param fila fila onde se realiza a pesquisa
     * @param element elemento a procurar
     * @return {@code true} se o elemento estiver na fila; {@code false} caso contrário
     */
    public static <E> boolean contem(ArrayQueue<E> fila, E element) {
        int numeroDeElementos = fila.size();
        boolean encontrou = false;

        for (int i = 0; i < numeroDeElementos; i++) {
            E atual = fila.front();
            if (Objects.equals(atual, element)) {
                encontrou = true;
            }

            fila.dequeue();
            fila.enqueue(atual);
        }

        return encontrou;
    }

    /*
     * Exercício 2b:
     *
     * O método percorre sempre os n elementos para restaurar a ordem original da
     * fila. Como front, dequeue e enqueue demoram tempo constante, o tempo de
     * execução é Θ(n), portanto O(n). O espaço adicional utilizado é O(1).
     */

    /*
     * Exercício 3a
     */

    /**
     * Verifica, em tempo linear, se um vetor de inteiros está ordenado por ordem
     * crescente.
     *
     * @param a vetor a verificar
     * @return {@code true} se o vetor estiver ordenado; {@code false} caso contrário
     */
    public static boolean estaOrdenado(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[i - 1]) {
                return false;
            }
        }

        return true;
    }

    /*
     * O método faz, no máximo, n - 1 comparações entre elementos consecutivos.
     * Cada comparação demora tempo constante, logo o tempo de execução é O(n).
     * Se encontrar um par fora de ordem, termina imediatamente.
     */

    /*
     * Exercício 3b:
     *
     * Não. O método estaOrdenado apenas prova que S está ordenada. Não prova que S
     * contém exatamente os mesmos elementos de E. Por exemplo, para E = [2, 1],
     * S = [1, 3] está ordenada, mas não é uma ordenação de E. Um teste completo
     * também tem de verificar que E e S têm os mesmos elementos, incluindo o
     * número de ocorrências de cada um.
     */

    /*
     * Exercício 4a:
     *
     * Considerando amontoados orientados ao máximo e e < f < g < h < i, existem
     * oito amontoados diferentes. A raiz tem obrigatoriamente de ser i. Abaixo de
     * cada árvore apresenta-se também o respetivo vetor por ordem de níveis.
     *
     *        i                 i                 i                 i
     *      /   \             /   \             /   \             /   \
     *     g     h           g     h           h     g           h     g
     *    / \               / \               / \               / \
     *   e   f             f   e             e   f             f   e
     *
     * [i,g,h,e,f]       [i,g,h,f,e]       [i,h,g,e,f]       [i,h,g,f,e]
     *
     *
     *        i                 i                 i                 i
     *      /   \             /   \             /   \             /   \
     *     h     f           h     f           h     e           h     e
     *    / \               / \               / \               / \
     *   e   g             g   e             f   g             g   f
     *
     * [i,h,f,e,g]       [i,h,f,g,e]       [i,h,e,f,g]       [i,h,e,g,f]
     *
     * Não há outros: i tem de ocupar a raiz e o nó da esquerda tem dois filhos,
     * pelo que só pode conter g ou h. Se contiver g, existem 2 possibilidades;
     * se contiver h, existem 6 possibilidades. No total, 2 + 6 = 8.
     */

    /*
     * Exercício 4b:
     *
     * Sim. Um vetor ordenado por ordem decrescente satisfaz a propriedade de um
     * amontoado orientado ao máximo: qualquer elemento pai aparece antes dos seus
     * filhos no vetor e, portanto, é maior ou igual a eles.
     *
     * O inverso é falso. Uma fila de prioridades representada por um amontoado
     * garante apenas que cada pai é maior ou igual aos seus filhos; não exige que
     * elementos em ramos diferentes estejam ordenados entre si. Por exemplo,
     * [i, g, h, e, f] é um amontoado válido, mas não está por ordem decrescente.
     */

    /*
     * Exercício 5a:
     *
     * A comparação com a maior chave deve ser feita antes de chamar rank. Se a
     * nova chave for maior, a posição de inserção é imediatamente size e não é
     * necessário fazer pesquisa binária nem deslocar elementos.
     *
     * public void put(Key key, Value val) {
     *     if (size == 0 || keys[size - 1].compareTo(key) < 0) {
     *         keys[size] = key;
     *         vals[size] = val;
     *         size++;
     *         return;
     *     }
     *
     *     int i = rank(key);
     *     if (i < size && keys[i].compareTo(key) == 0) {
     *         vals[i] = val;
     *         return;
     *     }
     *
     *     for (int j = size; j > i; j--) {
     *         keys[j] = keys[j - 1];
     *         vals[j] = vals[j - 1];
     *     }
     *
     *     keys[i] = key;
     *     vals[i] = val;
     *     size++;
     * }
     *
     * No caso otimizado são executadas apenas uma comparação e duas atribuições,
     * todas operações de tempo constante. Pressupõe-se, como no enunciado, que
     * existe espaço livre nos vetores.
     */

    /*
     * Exercício 5b:
     *
     * Ao inserir n chaves distintas por ordem crescente, cada nova chave é maior
     * do que todas as que já estão na tabela. Cada inserção usa, por isso, o caso
     * de tempo constante da alínea anterior. O tempo total é
     *
     *                  n × O(1) = O(n).
     */

    /*
     * Exercício 6a:
     *
     * As chaves por ordem crescente são:
     *
     *                  e, i, n, o, r, s, u, v
     *
     * Uma possível ordem de inserção que produz uma árvore com altura mínima é:
     *
     *                  r, n, u, i, o, s, v, e
     *
     * Inserindo as chaves por esta ordem, obtém-se:
     *
     *                         r
     *                       /   \
     *                      n     u
     *                     / \   / \
     *                    i   o s   v
     *                   /
     *                  e
     *
     * A árvore tem quatro níveis. Com oito chaves não é possível usar menos de
     * quatro níveis, pois uma árvore binária com três níveis contém, no máximo,
     * 1 + 2 + 4 = 7 nós.
     */

    /*
     * Exercício 6b:
     *
     * A árvore está equilibrada e tem altura proporcional a log n. Uma pesquisa
     * percorre apenas um caminho desde a raiz até uma chave ou uma referência
     * null, pelo que o seu tempo de execução é O(log n).
     */

    /**
     * Remove os elementos repetidos de um vetor recorrendo a uma árvore binária
     * de pesquisa. O resultado é apresentado por ordem crescente.
     *
     * @param a vetor de inteiros
     * @return um novo vetor com os elementos de {@code a}, sem repetições
     */
    public static int[] unicos(int[] a) {
        BST<Integer, Boolean> arvore = new BST<>();

        for (int element : a) {
            arvore.put(element, true);
        }

        int[] resultado = new int[arvore.size()];
        int i = 0;
        for (int element : arvore) {
            resultado[i++] = element;
        }

        return resultado;
    }

    /*
     * Exercício 7b:
     *
     * São feitas n inserções na BST. Se a árvore estiver equilibrada, cada inserção
     * demora O(log n), perfazendo O(n log n). Criar o vetor e percorrer a árvore
     * por ordem crescente demora O(n), pelo que o custo total continua O(n log n).
     *
     * Como a BST comum não garante equilíbrio, no pior caso pode degenerar numa
     * lista e as inserções demoram O(n²) no total. O espaço adicional é O(n).
     */

    /**
     * Executa exemplos simples para os três primeiros exercícios. Os exercícios
     * 4, 5 e 6 contêm respostas teóricas e desenhos.
     *
     * @param args argumentos da linha de comandos, não utilizados
     */
    public static void main(String[] args) {
        char[] algarismos = {'1', '3', '5', '3', '1'};
        System.out.println("Exercício 1: " + converter(algarismos));

        ArrayQueue<String> fila = new ArrayQueue<>();
        fila.enqueue("Ana");
        fila.enqueue("Bruno");
        fila.enqueue("Carla");
        System.out.println("Exercício 2 — contém Bruno: " + contem(fila, "Bruno"));
        System.out.println("Exercício 2 — contém Daniel: " + contem(fila, "Daniel"));

        int[] ordenado = {1, 2, 2, 5, 8};
        int[] desordenado = {1, 4, 3, 8};
        System.out.println("Exercício 3 — " + Arrays.toString(ordenado)
                + " está ordenado: " + estaOrdenado(ordenado));
        System.out.println("Exercício 3 — " + Arrays.toString(desordenado)
                + " está ordenado: " + estaOrdenado(desordenado));

        int[] repetidos = {7, 2, 7, 4, 2, 9, 4};
        System.out.println("Exercício 7 — elementos únicos: "
                + Arrays.toString(unicos(repetidos)));
    }
}
