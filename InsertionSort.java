
/**
 * Insertion sort
 * 
 * Algoritmos e Estruturas de Dados 2023-24, Faculdade de Ciências, Universidade
 * de Lisboa
 * 
 * @author Sedgewick and Waine, Algorithms, 4th edition, Addison-Wesley
 */

public class InsertionSort {

	public static <E extends Comparable<? super E>> void sort(E[] a) {
		for (int i = 1; i < a.length; i++) // Insert a[i] among a[i-1], a[i-2], a[i-3]... ..
			for (int j = i; j > 0 && Sorter.less(a[j], a[j - 1]); j--)
				Sorter.exch(a, j, j - 1);
	}
}
