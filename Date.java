
import java.util.Objects;

/**
 * Uma classe que representa uma data de calendário com componentes de dia, mês e ano.
 * Esta classe implementa Comparable para permitir a ordenação cronológica de datas.
 * 
 * Algoritmos e Estruturas de Dados 2024-25, Faculdade de Ciências, Universidade
 * de Lisboa
 */
public class Date implements Comparable<Date> {

	public final int day;
    public final int month;
    public final int year;
    
    /**
     * Constrói uma nova Data com os valores especificados de dia, mês e ano.
     *
     * @param d o dia do mês
     * @param m o mês do ano
     * @param y o ano
     * @requires d >= 1 && d <= 31
     * @requires m >= 1 && m <= 12
     */
    public Date(int d, int m, int y) {
        day = d;
        month = m;
        year = y;
    }
    
    /**
     * Compara esta Data com outra Data para ordenação cronológica.
     * Primeiro compara anos, depois meses e finalmente dias.
     *
     * @param that a Data a comparar com esta Data
     * @requires that != null
     * @return um inteiro positivo se esta Data for posterior à Data especificada,
     *         um inteiro negativo se esta Data for anterior à Data especificada,
     *         ou zero se as datas forem iguais
     */

    public int compareTo(Date that) {
        if (this.year > that.year)
            return +1;
        if (this.year < that.year)
            return -1;
        if (this.month > that.month)
            return +1;
        if (this.month < that.month)
            return -1;
        if (this.day > that.day)
            return +1;
        if (this.day < that.day)
            return -1;
        return 0;
    }

	
    /**
     * Determina se esta Data é igual ao objeto especificado.
     * Duas Datas são consideradas iguais se tiverem os mesmos valores de dia, mês e ano.
     *
     * @param obj o objeto a comparar com esta Data
     * @return verdadeiro se os objetos forem iguais, falso caso contrário
     */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Date other = (Date) obj;
		return day == other.day && month == other.month && year == other.year;
	}
	
    

	@Override
	public int hashCode() {
		return Objects.hash(day, month, year);
	}
	
    /**
     * Devolve uma representação em string desta Data.
     */
    public String toString() {
        return day + "/" + month + "/" + year;
    }
}