import java.security.Key;

public class ResolucaoExames{
    public static void main(String[] args) {
        //exercicio 1, exame 2025 1 fase
        Queue<String> fila = new LinkedQueue<>();
        fila.enqueue("A");
        fila.enqueue("B");
        fila.enqueue("C");
        Queue<String> filaInvertida = inverter(fila);

        System.out.println("Fila original: ");
        while(!fila.isEmpty()) {
            System.out.println(fila.front());
            fila.dequeue();
        }

        System.out.println("Fila invertida: ");
        while(!filaInvertida.isEmpty()) {
            System.out.println(filaInvertida.front());
            filaInvertida.dequeue();
        }

        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {5, 4, 3, 2, 1};

        System.out.println("Array 1 está ordenado? " + estaOrdenado(array1));
        System.out.println("Array 2 está ordenado? " + estaOrdenado(array2));

        int[] array3 = {0, 1, 2, 2, 0, 0, 1};
        System.out.println("Número de ocorrências do primeiro elemento: " + contaOcorrencias(array3));

        int base = 2;
        int expoente = 10;
        System.out.println(base + " elevado a " + expoente + " é: " + calculaPotencia(base, expoente));
    }

    //exercicio 2, exame 2025 1 fase
    public static <E> Queue<E> inverter(Queue<E> original){
        Stack<E> pilha = new LinkedStack<>();
        Queue<E> novaFila = new LinkedQueue<>();

        // We extract elements and enqueue them back to preserve the original queue
        int tamanho = original.size();
        for(int i = 0; i < tamanho; i++){
            E elemento = original.front();
            pilha.push(elemento);
            original.enqueue(elemento);
            original.dequeue();
        }

        while(!pilha.isEmpty()){
            novaFila.enqueue(pilha.peek()); // Stack.pop() returns void, so we peek() first
            pilha.pop();
        }

        return novaFila;
    }

    //exercicio 3, exame 2023 1 fase
    public static boolean estaOrdenado(int[] a){
        for(int i=1; i<a.length; i++){
            if(a[i] < a[i-1]){
                return false;
            }
        }
        return true;
    }

    //exercicio 8, exame 2023 1 fase
    // public void delete(Key key) {
    //     if (key == null) return; // Boas práticas: ignorar ou lançar excepção se a chave for nula
        
    //     // 1. Encontrar o índice da cadeia onde a chave se encontra
    //     int i = hash(key);
        
    //     // 2. Apagar a chave da tabela de símbolos sequencial correspondente
    //     st[i].delete(key);
    // }

    public static int contaOcorrencias(int[] a){
        if (a.length == 0) {
            return 0;
        }
        int alvo = a[0];
        return contaRecursivo(a, alvo, 1);

    }

    private static int contaRecursivo(int[] a, int alvo, int indiceAtual){
        if (indiceAtual == a.length){
            return 0;
        }

        int ocorrencias = 0;
        if (a[indiceAtual] == alvo){
            ocorrencias++;
        }

        return ocorrencias + contaRecursivo(a, alvo, indiceAtual + 1);
    }

    public static int calculaPotencia(int base, int expoente) {
        if (expoente == 0) {
            return 1;
        }
        if (expoente % 2 == 1) {
            return calculaImpar(base, expoente);
        } else {
            return calculaPar(base, expoente);
        }
    }

    private static int calculaImpar(int base, int expoente) {
        if (expoente == 0) {
            return 1;
        }
        return base * calculaPar(base, expoente - 1);
    }

    private static int calculaPar(int base, int expoente) {
        if (expoente == 0) {
            return 1;
        }
        if ((expoente/2) % 2 == 1) {
            System.out.println("Expoente: " + expoente + " é par, mas o resultado de expoente/2 é ímpar. Chamando calculaImpar.");
            return calculaImpar(base, expoente);
        } else {
            return calculaPar(base, expoente / 2) * calculaPar(base, expoente / 2);
        }
    }
}