
import java.util.Random;

/**
 * Métodos para escrever e testar algoritmos de ordenação.
 * 
 * Algoritmos e Estruturas de Dados 2023-24, Faculdade de Ciências, Universidade
 * de Lisboa
 * 
 * @author Sedgewick and Waine, Algorithms, 4th edition, Addison-Wesley
 */
public class Sorter {

	/**
	 * Um dado elemento é menor do que outro?
	 * 
	 * @param v Um elemento
	 * @param w Outro elemento
	 * @return true se v < w; false caso contrário
	 */
	public static <E extends Comparable<? super E>> boolean less(E v, E w) {
		return v.compareTo(w) < 0;
	}

	/**
	 * Trocar dois elementos num array
	 * 
	 * @param a O array
	 * @param i O índice de um dos elementos
	 * @param j O índice do outro elemento
	 */
	public static void exch(Object[] a, int i, int j) {
		Object t = a[i];
		a[i] = a[j];
		a[j] = t;
	}

	/**
	 * Os elementos de um array aparecem por ordem?
	 * 
	 * Este é teste verifica a correção de um algoritmo de ordenação desde que
	 * usemos apenas os métodos less e exch para manipular elementos do array.
	 * 
	 * @param a O array
	 * @return true se os elementos estão ordenados; false caso contrário
	 */
	public static <E extends Comparable<? super E>> boolean isSorted(E[] a) {
		for (int i = 1; i < a.length; i++)
			if (less(a[i], a[i - 1]))
				return false;
		return true;
	}

	/**
	 * Imprimir um array, um elemento por linha
	 * 
	 * @param a O array
	 */
	public static void print(Object[] a) {
		for (Object x : a)
			System.out.println(x);
	}

	/**
	 * Fisher–Yates shuffle
	 * 
	 * @param a O array a ordenar
	 */
	public static void shuffle(Object[] a) {
		Random rand = new Random();
		for (int i = a.length - 1; i > 0; i--)
			Sorter.exch(a, rand.nextInt(i + 1), i);
	}
}
