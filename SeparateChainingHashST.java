
/**
 * Uma tabela de dispersão com resolução de colisões por encadeamento separado.
 * 
 * Algoritmos e Estruturas de Dados 2024-25, Faculdade de Ciências, Universidade
 * de Lisboa
 * 
 * @author Sedgewick and Waine, Algorithms, 4th edition, Addison-Wesley
 *
 * @param <Key>   As chaves desta tabela de símbolos
 * @param <Value> Os valores desta tabela de símbolos
 */
public class SeparateChainingHashST<Key, Value> implements ST<Key, Value> {

	private static final int DEFAULT_CAPACITY = 997;
	private int m; // hash table size
	private SequentialSearchST<Key, Value>[] st; // array of ST objects
	private int size;

	public SeparateChainingHashST() {
		this(DEFAULT_CAPACITY);
	}

	@SuppressWarnings("unchecked")
	public SeparateChainingHashST(int m) { // Create M linked lists.
		this.m = m;
		st = (SequentialSearchST<Key, Value>[]) new SequentialSearchST[m];
		for (int i = 0; i < m; i++)
			st[i] = new SequentialSearchST<>();
	}

	private int hash(Key key) {
		return (key.hashCode() & 0x7fffffff) % m;
	}

	@Override
	public Value get(Key key) {
		return st[hash(key)].get(key);
	}

	@Override
	public void put(Key key, Value val) {
		SequentialSearchST<Key, Value> entry = st[hash(key)];
		size -= entry.size();
		entry.put(key, val);
		size += entry.size();
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public java.util.Iterator<Key> iterator() {
		java.util.ArrayList<Key> keys = new java.util.ArrayList<>();
		for (SequentialSearchST<Key, Value> chain : st)
			for (Key key : chain)
				keys.add(key);
		return keys.iterator();
	}
}
