
import java.util.Arrays;

/**
 * Mergesort
 * 
 * Algoritmos e Estruturas de Dados 2022-23, Faculdade de Ciências, Universidade
 * de Lisboa
 * 
 * @author Sedgewick and Waine, Algorithms, 4th edition, Addison-Wesley
 */
public class MergeSort {

	private static Comparable[] b; // auxiliary array for merges

	public static void bottomUpMergeSort(Comparable[] a) {
		b = new Comparable[a.length];
		for (int sz = 1; sz < a.length; sz = sz + sz)
			for (int lo = 0; lo < a.length - sz; lo += sz + sz)
				merge(a, lo, lo + sz - 1, Math.min(lo + sz + sz - 1, a.length - 1));
	}

	public static void topDownMergeSort(Comparable[] a) {
		b = new Comparable[a.length]; // Allocate space just once.
		topDownMergeSort(a, 0, a.length - 1);
	}

	private static void topDownMergeSort(Comparable[] a, int lo, int hi) {
		if (hi > lo) {
			int mid = lo + (hi - lo) / 2;
			topDownMergeSort(a, lo, mid); // Sort left half
			topDownMergeSort(a, mid + 1, hi); // Sort right half
			if (Sorter.less(a[mid + 1], a[mid]))
				merge(a, lo, mid, hi); // Merge results
		}
	}

	private static void merge(Comparable[] a, int lo, int mid, int hi) { // Merge a[lo..mid] with a[mid+1..hi].
		for (int k = lo; k <= hi; k++) // Copy a[lo..hi] to b[lo..hi]
			b[k] = a[k];
		int i = lo, j = mid + 1;
		for (int k = lo; k <= hi; k++) // Merge back to a[lo..hi]
			if (i > mid)
				a[k] = b[j++];
			else if (j > hi)
				a[k] = b[i++];
			else if (Sorter.less(b[j], b[i]))
				a[k] = b[j++];
			else
				a[k] = b[i++];
	}

	public static void main(String[] args) {
		Character a[] = { 'M', 'E', 'R', 'G', 'E', 'S', 'O', 'R', 'T', 'E', 'X', 'A', 'M', 'P', 'L', 'E' };
		bottomUpMergeSort(a);
		assert Sorter.isSorted(a);
		System.out.println(Arrays.toString(a));
	}
}
