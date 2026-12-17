package reivajh06;

public class Ellipse {

	public static Ellipse circle(double radius) {
		return new Ellipse(radius, radius);
	}

	private final double horizontalRadius;
	private final double verticalRadius;

	public Ellipse(double horizontalRadius, double verticalRadius) {
		this.horizontalRadius = horizontalRadius;
		this.verticalRadius = verticalRadius;
	}

	public double hRadius() {
		return horizontalRadius;
	}

	public double vRadius() {
		return verticalRadius;
	}

	public double area() {
		return Math.PI * horizontalRadius * verticalRadius;
	}

	public double perimeter() {
		return Math.PI * (3 * (horizontalRadius + verticalRadius) - Math.sqrt((3 * horizontalRadius + verticalRadius) * (horizontalRadius + 3 * verticalRadius)));
	}

	@Override
	public String toString() {
		return "Ellipse{" +
				"Horizontal radius=" + horizontalRadius +
				", Vertical radius=" + verticalRadius +
				'}';
	}
}
