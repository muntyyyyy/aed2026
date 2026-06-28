package serie05pilhas;

import java.util.Arrays;

/**
 * Implementação de uma pilha utilizando um array circular.
 * 
 * @author Algoritmos e Estruturas de Dados 2024-25, Faculdade de Ciências,
 *         Universidade de Lisboa
 *
 * @param <E> O tipo dos elementos da pilha
 */
public class ArrayStack<E> implements Stack<E> {

	/**
	 * Array utilizado para guardar os elementos na pilha
	 */
	private E[] data;

	/**
	 * Número de elementos na pilha
	 */
	private int size;

	/**
	 * A capacidade da pilha por omissão
	 */
	private static final int DEFAULT_CAPACITY = 8;

	/**
	 * Criar uma pilha vazia
	 */
	public ArrayStack() {
		data = (E[]) new Object[DEFAULT_CAPACITY];
	}

	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	@Override
	public E peek() {
		return data[size - 1];
	}

	@Override
	public void push(E e) {
		if (size == data.length)
			resize(size * 2);
		data[size++] = e;
	}

	@Override
	public void pop() {
		data[--size] = null;
		if (size > 0 && size == data.length / 4)
			resize(data.length / 2);
	}

	/**
	 * Redimensionar o array
	 * 
	 * @param capacity A nova capacidade do array
	 */
	private void resize(int capacity) {
		data = Arrays.copyOf(data, capacity);
	}
	
	@Override
	public String toString() {
		return Arrays.toString(Arrays.copyOf(data, size));
	}
}
