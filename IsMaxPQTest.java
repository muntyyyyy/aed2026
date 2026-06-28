
import org.junit.jupiter.api.Test;

/**
 * Uma classe para testar um método, IsMaxPQ.isMaxPQ(a), que verifique se um
 * vetor a é uma fila de prioridades orientada para o máximo
 * 
 * @author Algoritmos e Estruturas de Dados 2023-24, Faculdade de Ciências,
 *         Universidade de Lisboa
 */
class IsMaxPQTest {

	@Test
	void testVazio() {
		Character[] a = { ' ' };
		assert (IsMaxPQ.isMaxPQ(a));
	}

	@Test
	void testTres() {
		Character[] a = { ' ', 'b', 'a' };
		assert (IsMaxPQ.isMaxPQ(a));
	}

	@Test
	void testQuatro() {
		Character[] a = { ' ', 'c', 'b', 'a' };
		assert (IsMaxPQ.isMaxPQ(a));
	}

	@Test
	void testCinco() {
		Character[] a = { ' ', 'z', 'd', 'b', 'c' };
		assert (IsMaxPQ.isMaxPQ(a));
	}

	@Test
	void testDecrescente() {
		Character[] a = { ' ', 'f', 'e', 'd', 'c', 'b', 'a' };
		assert (IsMaxPQ.isMaxPQ(a));
	}

	@Test
	void testIguais() {
		Character[] a = { ' ', 'a', 'a', 'a', 'a', 'a', 'a' };
		assert (IsMaxPQ.isMaxPQ(a));
	}

	@Test
	void testCrescente() {
		Character[] a = { ' ', 'a', 'b', 'c' };
		assert (!IsMaxPQ.isMaxPQ(a));
	}

	@Test
	void testTresNao() {
		Character[] a = { ' ', 'a', 'b' };
		assert (!IsMaxPQ.isMaxPQ(a));
	}

	@Test
	void testCincoNao() {
		Character[] a = { ' ', 'x', 'z', 'e', 'c' };
		assert (!IsMaxPQ.isMaxPQ(a));
	}

}
