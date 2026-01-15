import java.util.Scanner;

public class PlanetClash {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		Sphere s1 = new Sphere(s.nextDouble(), s.nextDouble(), s.nextDouble(), s.nextDouble());
		Sphere s2 = new Sphere(s.nextDouble(), s.nextDouble(), s.nextDouble(), s.nextDouble());
		s.close();
		System.out.println(String.format("%.2f", s1.volume()));
		System.out.println(String.format("%.2f", s2.volume()));
		if (s1.collision(s2))
			System.out.println("no collision");
		else
			System.out.println("collision");
	}

}
