/**
 * Uma implementação da pilha com uma lista simplemente ligada.
 * 
 * @author Algoritmos e Estruturas de Dados 2024-25, Faculdade de Ciências,
 *         Universidade de Lisboa
 *
 * @param <E> O tipo dos elementos da pilha
 */
public class LinkedStack<E> implements Stack<E> {

	/**
	 * Os nós desta pilha
	 */
	private class Node {
		E item;
		Node next;
	}

	/**
	 * Topo da pilha O nó que foi mais recentemente adicionado
	 */
	private Node first;

	@Override
	public boolean isEmpty() {
		return first == null;
	}

	@Override
	public void push(E item) {
		Node oldfirst = first;
		first = new Node();
		first.item = item;
		first.next = oldfirst;
	}

	@Override
	public E peek() {
		return first.item;
	}

	@Override
	public void pop() {
		first = first.next;
	}
}
