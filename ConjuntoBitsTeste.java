
import org.junit.jupiter.api.Test;

/**
 * Uma classe para testar a classe ConjuntoBits.
 * 
 * * @author Algoritmos e Estruturas de Dados 2023-24, Faculdade de Ciências,
 * Universidade de Lisboa
 */
class ConjuntoBitsTeste {

	@Test
	void testVazio() {
		assert new ConjuntoBits().toString().equals("{}");
	}

	@Test
	void testSingular() {
		System.out.println(new ConjuntoBits().adicionar(5));
		assert new ConjuntoBits().adicionar(5).toString().equals("{5}");
	}

	@Test
	void testBinario() {
		System.out.println(new ConjuntoBits().adicionar(55).adicionar(8));
		assert new ConjuntoBits().adicionar(55).adicionar(8).toString().equals("{55, 8}");
	}

	@Test
	void testNaoContemVazio() {
		assert !new ConjuntoBits().contem(5);
	}

	@Test
	void testContemBinario() {
		assert new ConjuntoBits().adicionar(55).adicionar(8).contem(55);
	}

	@Test
	void testContemNaoBinario() {
		assert !new ConjuntoBits().adicionar(5).adicionar(8).contem(13);
	}

	@Test
	void testCardinalVazio() {
		assert new ConjuntoBits().cardinal() == 0;
	}

	@Test
	void testCardinalSingular() {
		assert new ConjuntoBits().adicionar(5).cardinal() == 1;
	}

	@Test
	void testCardinalBinario() {
		assert new ConjuntoBits().adicionar(5).adicionar(8).cardinal() == 2;
	}
}
