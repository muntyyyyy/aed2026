
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * FrequencyCounter é um cliente de tabela de símbolos que encontra o número de
 * ocorrências de cada string (com pelo menos tantos caracteres quanto um
 * determinado comprimento limite) num ficheiro e, em seguida, itera pelas
 * chaves para encontrar a que ocorre com maior frequência.
 * 
 * Algoritmos e Estruturas de Dados 2024-25, Faculdade de Ciências, Universidade
 * de Lisboa
 * 
 * @author Sedgewick and Waine, Algorithms, 4th edition, Addison-Wesley
 */
public class FrequencyCounter {

	/**
	 * Lê palavras de um scanner e constrói uma tabela de símbolos que associa
	 * cada palavra ao seu número de ocorrências. Palavras com menos do que
	 * {@code minlen} caracteres são ignoradas.
	 *
	 * @param sc     O scanner de onde ler as palavras
	 * @param minlen O comprimento da menor palavra a inserir
	 * @return       Uma tabela de símbolos com as frequências das palavras no texto
	 */
	private static ST<String, Integer> insert(Scanner sc, int minlen) {
		ST<String, Integer> st = new SequentialSearchST<>();
		while (sc.hasNext()) {
			String word = sc.next();
			if (word.length() >= minlen) // Ignorar chaves pequenas
				if (!st.contains(word))
					st.put(word, 1);
				else
					st.put(word, st.get(word) + 1);
		}
		return st;
	}

	/**
	 * Determina a chave com maior valor associado na tabela de símbolos,
	 * percorrendo todas as chaves e comparando as respetivas frequências.
	 *
	 * @param st A tabela de símbolos
	 * @return O maior elemento na tabela ou a string vazia se a tabela estiver
	 *         vazia
	 */
	private static String max(ST<String, Integer> st) {
		String max = "";
		st.put(max, 0);
		for (String word : st)
			if (st.get(word) > st.get(max))
				max = word;
		return max;
	}

	/**
	 * Lê o ficheiro {@code lusiadas.txt}, conta as ocorrências de cada palavra e
	 * imprime a palavra mais frequente, o seu número de ocorrências e o número
	 * total de palavras distintas no texto.
	 *
	 * @param args Argumentos da linha de comandos (não utilizados)
	 * @throws FileNotFoundException Se o ficheiro de entrada não for encontrado
	 */
	public static void main(String[] args) throws FileNotFoundException {
		ST<String, Integer> sc = insert(new Scanner(new File("lusiadas.txt")), 4);
		String max = max(sc);
		System.out.println("Palavra mais frequente é '" + max + "', com " + sc.get(max) + " ocorrências");
		System.out.println("Numero de palavras distintas " + sc.size());
	}
}
