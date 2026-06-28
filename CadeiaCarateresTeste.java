
import org.junit.jupiter.api.Test;

/**
 * Uma classe para testar a classe CadeiaCarateres.
 * 
 * * @author Algoritmos e Estruturas de Dados 2024-25, Faculdade de Ciências,
 * Universidade de Lisboa
 */
class CadeiaCarateresTeste {

	@Test
	void testVazia() {
		assert new CadeiaCarateresVetor().toString().equals("");
	}

	@Test
	void testConcatSing1() {
		assert new CadeiaCarateresVetor().concat(new CadeiaCarateresVetor('a')).toString().equals("a");
	}

	@Test
	void testConcatSing2() {
		assert new CadeiaCarateresVetor('a').concat(new CadeiaCarateresVetor()).toString().equals("a");
	}

	@Test
	void testConcatVarias() {
		CadeiaCarateres c = new CadeiaCarateresVetor('a').concat(new CadeiaCarateresVetor('b'));
		assert c.concat(c).toString().equals("abab");
	}

	@Test
	void testSubVazia() {
		assert new CadeiaCarateresVetor().subcadeia(0, 0).toString().equals("");
	}

	@Test
	void testSubVaziaBis() {
		assert new CadeiaCarateresVetor('a').subcadeia(0, 0).toString().equals("");
	}

	@Test
	void testSubQuad() {
		CadeiaCarateres c = new CadeiaCarateresVetor('a').concat(new CadeiaCarateresVetor('b'));
		assert c.concat(c).subcadeia(1, 3).toString().equals("ba");
	}

	@Test
	void testSubQuadBis() {
		CadeiaCarateres c = new CadeiaCarateresVetor('a').concat(new CadeiaCarateresVetor('b'));
		assert c.concat(c).subcadeia(0, 4).toString().equals("abab");
	}

	@Test
	void testSubQuadTris() {
		CadeiaCarateres c = new CadeiaCarateresVetor('a').concat(new CadeiaCarateresVetor('b'));
		assert c.concat(c).subcadeia(2, 2).toString().equals("");
	}
}
