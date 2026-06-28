
/**
 * Algoritmos e Estruturas de Dados 2023-24, Faculdade de Ciências, Universidade
 * de Lisboa
 * 
 * @author Sedgewick and Waine, Algorithms, 4th edition, Addison-Wesley
 */
public class HeapSort {

	public static <E extends Comparable<? super E>> void sort(E[] a) {
		int n = a.length - 1;
		// heapify
		for (int k = n / 2; k >= 1; k--)
			sink(a, k, n);
		// sortdown
		while (n > 1) {
			Sorter.exch(a, 1, n--);
			sink(a, 1, n);
		}
	}

	private static <E extends Comparable<? super E>> void sink(E[] a, int k, int n) {
		while (2 * k <= n) {
			int j = 2 * k;
			if (j < n && Sorter.less(a[j], a[j + 1]))
				j++;
			if (!Sorter.less(a[k], a[j]))
				break;
			Sorter.exch(a, k, j);
			k = j;
		}
	}
}
