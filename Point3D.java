
import java.util.Scanner;

/**
 * Pontos num espaço tridimensional
 * 
 * @author Algoritmos e Estruturas de Dados 2024-25, Faculdade de Ciências,
 *         Universidade de Lisboa
 */
public class Point3D implements Comparable<Point3D> {

	private final double x, y, z;

	public Point3D(double x, double y, double z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public Point3D(Scanner in) {
		this(in.nextDouble(), in.nextDouble(), in.nextDouble());
	}

	@Override
	public int compareTo(Point3D that) {
		return 0; // TODO
	}

	public double distanciaOrigem() {
		return Math.sqrt(x * x + y * y + z * z);
	}

	@Override
	public String toString() {
		return "(" + x + ", " + y + ", " + z + ")";
	}
}
