
/**
 * Selection sort
 * 
 * Algoritmos e Estruturas de Dados 2023-24, Faculdade de Ciências, Universidade
 * de Lisboa
 * 
 * @author Sedgewick and Waine, Algorithms, 4th edition, Addison-Wesley
 */
public class SelectionSort {

	public static <E extends Comparable<? super E>> void sort(E[] a) {
		for (int i = 0; i < a.length; i++) {
			int min = i;
			for (int j = i + 1; j < a.length; j++)
				if (Sorter.less(a[j], a[min]))
					min = j;
			Sorter.exch(a, i, min);
		}
	}
}
