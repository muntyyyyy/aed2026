
import java.util.Random;
import org.junit.jupiter.api.Test;

/**
 * Testes para um conjunto implementado com uma classe MoveToFrontSet.
 * 
 * Os testes são baseados em dois axiomas:
 * 1. Nenhum elemento pertence ao conjunto vazio
 * 2. x pertence ao conjunto (S uniao {y}) se
 * 2a) x = y ou
 * 2b) x pertence a S
 * para todo o conjunto S e elementos x e y.
 * 
 * @author Algoritmos e Estruturas de Dados 2023-24, Faculdade de Ciências,
 *         Universidade de Lisboa
 */
class MoveToFrontSetTest {

	@Test
	void testTresTigres() {
		MoveToFrontSet<String> s = new MoveToFrontSet<>();
		s.add("um");
		s.add("tigre");
		s.add("dois");
		s.add("tigres");
		s.add("tres");
		s.add("tigres");
		System.out.println(s);
		assert (s.toString().equals("[tigres, tres, dois, tigre, um]"));
	}
	
	@Test
	void testNoElementInEmptySet() {
		// Nenhum elemento está no conjunto vazio
		assert !new MoveToFrontSet<Integer>().contains(randomElem());
	}

	@Test
	void testAddYtoSContainsX() {
		// Seja S' o conjunto obtido adicionando y a S
		// Então S' contém x <==> x == y ou S contém x
		for (int i = 0; i < NUMBER_OF_TESTS; i++) {
			// Um conjunto e dois elementos, gerados aleatoriamente
			MoveToFrontSet<Integer> s = randomSet();
			int x = randomElem();
			int y = randomElem();
			boolean sContainsX = s.contains(x);
			s.add(y);
			System.out.println(s);
			assert s.contains(x) == (x == y || sContainsX);
		}
	}

	private static final int NUMBER_OF_TESTS = 1000;

	private static final int MAX_SET_SIZE = 4;

	private static final int MAX_ELEM = 6;

	private static Random rand = new Random();

	private static int randomElem() {
		return rand.nextInt(MAX_ELEM);
	}

	static MoveToFrontSet<Integer> randomSet() {
		MoveToFrontSet<Integer> set = new MoveToFrontSet<>();
		int size = rand.nextInt(MAX_SET_SIZE);
		for (int i = 0; i < size; i++)
			set.add(randomElem());
		return set;
	}
}
