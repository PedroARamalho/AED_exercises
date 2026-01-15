
public class Sphere {
	private Point3D centro;
	private double raio;

	public Sphere(double x, double y, double z, double raio) {
		this.centro = new Point3D(x, y, z);
		this.raio = raio;
		if (raio < 0) {
			System.out.printf("iv: C(%.1f,%.1f,%.1f) r=%.1f\n", x, y, z, raio);
			System.exit(0);
		}
	}

	public double volume() {
		return (4.0 / 3.0) * Math.PI * raio * raio * raio;
	}

	public boolean collision(Sphere cona) {
		if(this.centro.distance(cona.centro) < this.raio+cona.raio)
			return false; 
		return true;
	}
}
