package entities;

public class Entities {
	
	public double celsus;
	
	public double kelvin (double celsus) {
		return celsus + 273.15;
	}
	
	public double reaumur (double celsus) {
		return celsus * 0.8;
	}
	
	public double RA (double celsus) {
		return celsus * 1.8 + 32;
	}

	public double F (double celsus) {
		return celsus * 1.8;
	}
}
