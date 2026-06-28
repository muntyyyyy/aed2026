
import org.junit.jupiter.api.Test;

/**
 * Uma classe para testar um algoritmo de ordenação com dois valores distintos
 * 
 * @author Algoritmos e Estruturas de Dados 2023-24, Faculdade de Ciências,
 *         Universidade de Lisboa
 */
class Ordenar2ChavesTeste {

	@Test
	void testVazio() {
		Boolean a[] = {};
		Ordenar2Chaves.sort(a, false);
		assert Sorter.isSorted(a);
	}

	@Test
	void testUnit() {
		Boolean a[] = { true };
		Ordenar2Chaves.sort(a, false);
		assert Sorter.isSorted(a);
	}

	@Test
	void testBinOrd() {
		Boolean a[] = { false, true };
		Ordenar2Chaves.sort(a, false);
		assert Sorter.isSorted(a);
	}

	@Test
	void testBinDesord() {
		Boolean a[] = { true, false };
		Ordenar2Chaves.sort(a, false);
		assert Sorter.isSorted(a);
	}

	@Test
	void testBinIguais() {
		Boolean a[] = { false, false };
		Ordenar2Chaves.sort(a, false);
		assert Sorter.isSorted(a);
	}

	@Test
	void testVariosIguais() {
		Boolean a[] = { false, false, false, false, false, false, false, false };
		Ordenar2Chaves.sort(a, false);
		assert Sorter.isSorted(a);
	}

	@Test
	void testVariosMix() {
		Boolean a[] = { false, true, false, true, true, false, true, false };
		Ordenar2Chaves.sort(a, false);
		assert Sorter.isSorted(a);
	}

	@Test
	void testVariosOrd() {
		Boolean a[] = { false, false, false, true, true, true, true, true };
		Ordenar2Chaves.sort(a, false);
		assert Sorter.isSorted(a);
	}

	@Test
	void testVariosInv() {
		Boolean a[] = { true, true, true, true, false, false, false };
		Ordenar2Chaves.sort(a, false);
		assert Sorter.isSorted(a);
	}

}
