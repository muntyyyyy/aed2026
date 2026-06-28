package teoricas10ordenacao;

/**
 * Bubblesort
 * 
 * Algoritmos e Estruturas de Dados 2023-24, Faculdade de Ciências, Universidade
 * de Lisboa
 */
public class BubbleSort {

	public static <E extends Comparable<? super E>> void sort(E[] a) {
		for (int i = a.length - 2; i >= 0; i--) {
			boolean exchanges = false;
			for (int j = 0; j <= i; j++)
				if (Sorter.less(a[j + 1], a[j])) {
					Sorter.exch(a, j, j + 1);
					exchanges = true;
				}
			if (!exchanges)
				return;
		}
	}
}
