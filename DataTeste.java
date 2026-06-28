
/**
 * Testes simples para a classe DataRadical.
 * Facilmente adaptável para a classe DataDiaMesAno.
 * 
 * @author Algoritmos e Estruturas de Dados 2023-24
 *         Faculdade de Ciências
 *         Universidade de Lisboa
 */
public class DataTeste {

	static void teste(int d, int m, int a) {
		System.out.print("in: " + d + "/" + m + "/" + a + "\t");
		System.out.println("out: " + new DataRadical(d, m, a));
	}
	public static void main(String[] args) {
		teste(15, 3, 2024);
		teste(28, 2, 2024);
		teste(29, 2, 2024);
		teste(1, 3, 2024);
		teste(31, 12, 2023);
		teste(1, 1, 2024);
		teste(12, 6, 1143);
	}
}
