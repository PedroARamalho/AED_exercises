import java.util.Scanner;

public class Client {

	private static double totalDistancia(Point[] c) {
		double result = 0;
		for(int i = 0; i < c.length-1; i++) {
			result += c[i].distance(c[i+1]);
		}
		return result;
	}
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		Point c[] = new Point[n];
		for (int i = 0; i < n; i++) {
			double x1 = s.nextDouble();
			double x2 = s.nextDouble();
			c[i] = new Point(x1, x2);
		}
		double d = totalDistancia(c);
		System.out.println(String.format("%.2f", d));
		s.close();
		// for(int i = 0; i < c.length; i++) {
		// System.out.println(c[i]);
		// }
	}

}
