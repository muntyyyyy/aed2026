
import java.util.Arrays;

/**
 * Quicksort
 * 
 * Algoritmos e Estruturas de Dados 2022-23, Faculdade de Ciências, Universidade
 * de Lisboa
 * 
 * @author Sedgewick and Waine, Algorithms, 4th edition, Addison-Wesley
 */
public class QuickSort {

	public static void sort(Comparable[] a) {
		Sorter.shuffle(a);
		sort(a, 0, a.length - 1);
	}

	private static void sort(Comparable[] a, int lo, int hi) {
		if (hi <= lo)
			return;
		int j = partition(a, lo, hi);
		sort(a, lo, j - 1);
		sort(a, j + 1, hi);
	}

	private static int partition(Comparable[] a, int lo, int hi) {
		int i = lo, j = hi + 1;
		Comparable v = a[lo];
		while (true) {
			while (Sorter.less(a[++i], v))
				if (i == hi)
					break;
			while (Sorter.less(v, a[--j]))
				if (j == lo)
					break;
			if (i >= j)
				break;
			Sorter.exch(a, i, j);
		}
		Sorter.exch(a, lo, j);
		return j;
	}

	public static void main(String[] args) {
		Character a[] = { 'Q', 'U', 'I', 'C', 'K', 'S', 'O', 'R', 'T', 'E', 'X', 'A', 'M', 'P', 'L', 'E' };
		sort(a);
		assert Sorter.isSorted(a);
		System.out.println(Arrays.toString(a));
	}
}
