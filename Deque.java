
/**
 * Interface para um deque mutável: uma colecção de objectos que podem ser
 * inseridos e removidos em qualquer uma das extremidades
 * 
 * @author Algoritmos e Estruturas de Dados 2023-24, Faculdade de Ciências,
 *         Universidade de Lisboa
 *
 * @param <E> O tipo dos elemento na fila
 */
public interface Deque<E> {

	/**
	 * Inserir um elemento na cabeça deste deque
	 * 
	 * @param e O elemento a inserir
	 */
	void addFirst(E item);

	/**
	 * Inserir um elemento na cauda deste deque
	 * 
	 * @param e O elemento a inserir
	 */
	void addLast(E item);

	/**
	 * Remover o elemento na cabeça deste deque
	 * 
	 * @returns O elemento que estava na cabeça do deque
	 * @requires O deque não está vazio
	 */
	E removeFirst();

	/**
	 * Remover o elemento na cauda deste deque
	 * 
	 * @returns O elemento que estava na cauda do deque
	 * @requires O deque não está vazio
	 */
	E removeLast();

	/**
	 * @return O número de elementos neste deque
	 */
	int size();

	/**
	 * @return true se o deque está vazio, false caso contrário
	 */
	default boolean isEmpty() {
		return size() == 0;
	}
}
