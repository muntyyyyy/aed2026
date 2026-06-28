
/**
 * Testes simples para a classe ConjuntoDeInteiros.
 * 
 * @author Algoritmos e Estruturas de Dados 2023-24
 *         Faculdade de Ciências
 *         Universidade de Lisboa
 */
public class ConjuntoDeInteirosTeste {

	public static void main(String[] args) {
		// 1. Teste válidos: contem
		// Conjunto unitário
		int[] c1 = {7};
		System.out.println(new ConjuntoDeInteiros(c1).contem(7));
		// Conjunto ordenado
		int[] c2 = {7, 45};
		System.out.println(new ConjuntoDeInteiros(c2).contem(7));
		System.out.println(new ConjuntoDeInteiros(c2).contem(45));
		// Conjunto ordenado
		int[] c3 = {7, 45, 325};
		System.out.println(new ConjuntoDeInteiros(c3).contem(7));
		System.out.println(new ConjuntoDeInteiros(c3).contem(45));
		System.out.println(new ConjuntoDeInteiros(c3).contem(325));
		// Conjunto nao ordenado
		int[] c4 = {45, 7};
		System.out.println(new ConjuntoDeInteiros(c4).contem(7));
		System.out.println(new ConjuntoDeInteiros(c4).contem(45));
		// Conjunto nao ordenado
		int[] c5 = {7, 325, 45};
		System.out.println(new ConjuntoDeInteiros(c5).contem(7));
		System.out.println(new ConjuntoDeInteiros(c5).contem(45));
		System.out.println(new ConjuntoDeInteiros(c5).contem(325));

		System.out.println();
		
		// 2. Teste inválidos: não contem
		// Conjunto vazio
		int[] c11 = {};
		System.out.println(new ConjuntoDeInteiros(c11).contem(37));
		// Conjunto unitário
		int[] c12 = {7};
		System.out.println(new ConjuntoDeInteiros(c12).contem(5));
		// Conjunto ordenado
		int[] c13 = {7, 45};
		System.out.println(new ConjuntoDeInteiros(c13).contem(3));
		System.out.println(new ConjuntoDeInteiros(c13).contem(25));
		System.out.println(new ConjuntoDeInteiros(c13).contem(8735));
		// Conjunto nao ordenado
		int[] c14 = {45, 7};
		System.out.println(new ConjuntoDeInteiros(c14).contem(3));
		System.out.println(new ConjuntoDeInteiros(c14).contem(25));
		System.out.println(new ConjuntoDeInteiros(c14).contem(8735));
	}

}
