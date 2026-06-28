
/**
 * Uma classe para testar uma tabela de símbolos SequentialSearchST.
 * 
 * Testa os métodos isEmpty, get, put e delete. Deve ser adaptada (linhas 16-26
 * apenas) para BinarySearchTree.
 * 
 * Algoritmos e Estruturas de Dados 2024-25, Faculdade de Ciências, Universidade
 * de Lisboa
 * 
 * @author Vasco T. Vasconcelos
 */
public class TestSequentialSearchST {

	public static void main(String[] args) {
		ST<String, Integer> st0 = new SequentialSearchST<>();
		ST<String, Integer> st1 = new SequentialSearchST<>();
		st1.put("A", 1);
		ST<String, Integer> st2 = new SequentialSearchST<>();
		st2.put("A", 1);
		st2.put("B", 2);
		ST<String, Integer> st3 = new SequentialSearchST<>();
		ST<String, Integer> st4 = new SequentialSearchST<>();
		ST<String, Integer> st5 = new SequentialSearchST<>();
		ST<String, Integer> st6 = new SequentialSearchST<>();
		ST<String, Integer> st7 = new SequentialSearchST<>();
		ST<String, Integer> st8 = new SequentialSearchST<>();
		ST<String, Integer> st9 = new SequentialSearchST<>();
		ST<String, Integer> st10 = new SequentialSearchST<>();

		// isEmpty
		assert st0.isEmpty(); // isEmpty(make())
		assert !st1.isEmpty(); // !isEmpty(put(M, K, V))

		// get after put
		assert st1.get("A") == 1; // get(put(M, K, V), K) = V
		assert st1.get("B") == st0.get("B"); // get(put(M, K, V), K1) = get(M, K1) when K != K1

		// contains
		assert !st0.contains("A"); // !contains(make(),K)
		assert st1.contains("A"); // contains(put(M, K, V), K)
		assert st2.contains("A") == st1.contains("A"); // contains(put(M, K, V),K1) <==> contains(M,K1);

		// delete
		// delete(make(), K) = make()
		st3.delete("X");
		assert st3.size() == st0.size();
		assert st3.contains("X") == st0.contains("X");
		// remove(put(M, K, V), K) = remove(M, K)
		st4.put("A", 1);
		st4.delete("A");
		assert st4.size() == st0.size();
		assert st4.contains("A") == st0.contains("A");
		assert st4.contains("B") == st0.contains("B");
		// remove(put(M, K, V), K1) = put(remove(M, K1), K, V) when K != K1
		st5.put("A", 1);
		st5.put("B", 2);
		st5.delete("C");
		st6.put("A", 1);
		st6.delete("C");
		st6.put("B", 2);
		assert st5.size() == st5.size();
		assert st5.contains("A") == st6.contains("A");
		assert st5.contains("B") == st6.contains("B");
		assert st5.contains("C") == st6.contains("C");

		// put after put
		// put(put(M, K, V), K1, V1) = put(put(M, K1, V1), K, V) when K != K1
		st7.put("A", 1);
		st7.put("B", 1);
		st8.put("B", 1);
		st8.put("A", 1);
		assert st7.size() == st8.size();
		assert st7.contains("A") == st8.contains("A");
		assert st7.contains("B") == st8.contains("B");
		assert st7.contains("C") == st8.contains("C");
		// put(put(M, K, V), K, V1) = put(M, K, V1)
		st9.put("A", 1);
		st9.put("A", 1);
		st10.put("A", 1);
		assert st9.size() == st10.size();
		assert st9.contains("A") == st10.contains("A");
		assert st9.contains("B") == st10.contains("B");
	}
}