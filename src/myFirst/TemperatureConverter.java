package myFirst;

public class TemperatureConverter {
	static double cel;
	static double c;
	static double f;

	public static void main(String[] args) {
		TemperatureConverter t1 = new TemperatureConverter();
		cel = 30;
		f = ((cel * 9 / 5) + 32);
		c = ((f - 32) * 5 / 9);
		t1.temp();
	}

	void temp() {
		System.out.println("celcius value: " + c);
		System.out.println("fahrenheit value: " + f);
	}

}
