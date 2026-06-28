
import java.util.Iterator;

/**
 * Uma tabela de dispersão com resolução de colisões por endereçamewnto aberto,
 * sondagem linear.
 * 
 * Algoritmos e Estruturas de Dados 2024-25, Faculdade de Ciências, Universidade
 * de Lisboa
 * 
 * @author Sedgewick and Waine, Algorithms, 4th edition, Addison-Wesley
 *
 * @param <Key>   As chaves desta tabela de símbolos
 * @param <Value> Os valores desta tabela de símbolos
 */
public class LinearProbingHashST<Key, Value> implements ST<Key, Value> {

	private static final int DEFAULT_CAPACITY = 16;
	/**
	 * O número de chaves nesta tabela
	 */
	private int n;
	/**
	 * Capacidade, o número de entradas nos vetores de chaves e valores
	 */
	private int m;
	private Key[] keys;
	private Value[] vals;

	public LinearProbingHashST() {
		this(DEFAULT_CAPACITY);
	}

	@SuppressWarnings("unchecked")
	public LinearProbingHashST(int capacity) {
		keys = (Key[]) new Object[capacity];
		vals = (Value[]) new Object[capacity];
		m = capacity;
	}

	private int hash(Key key) {
		return (key.hashCode() & 0x7fffffff) % m;
	}

	private void resize(int capacity) {
		LinearProbingHashST<Key, Value> t = new LinearProbingHashST<>(capacity);
		for (int i = 0; i < m; i++)
			if (keys[i] != null)
				t.put(keys[i], vals[i]);
		keys = t.keys;
		vals = t.vals;
		m = t.m;
	}

	@Override
	public void put(Key key, Value val) {
		if (n >= m / 2)
			resize(2 * m);
		int i;
		for (i = hash(key); keys[i] != null; i = (i + 1) % m)
			if (keys[i].equals(key)) {
				vals[i] = val;
				return;
			}
		keys[i] = key;
		vals[i] = val;
		n++;
	}

	@Override
	public Value get(Key key) {
		for (int i = hash(key); keys[i] != null; i = (i + 1) % m)
			if (keys[i].equals(key))
				return vals[i];
		return null;
	}

	@Override
	public void delete(Key key) {
		if (!contains(key))
			return;
		int i = hash(key);
		while (!key.equals(keys[i]))
			i = (i + 1) % m;
		keys[i] = null;
		vals[i] = null;
		i = (i + 1) % m;
		while (keys[i] != null) {
			Key keyToRedo = keys[i];
			Value valToRedo = vals[i];
			keys[i] = null;
			vals[i] = null;
			n--;
			put(keyToRedo, valToRedo);
			i = (i + 1) % m;
		}
		n--;
		if (n > 0 && n == m / 8)
			resize(m / 2);
	}

	@Override
	public int size() {
		return n;
	}

	@Override
	public Iterator<Key> iterator() {
		// TODO Auto-generated method stub
		return null;
	}
}
