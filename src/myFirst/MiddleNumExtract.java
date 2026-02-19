package myFirst;

public class MiddleNumExtract {

	public static void main(String[] args) {
		int number = 874;
		int value = (number % 100);
		int midvalue = value / 10;
		System.out.println(value);
		System.out.println("Middle value:"+midvalue);
	}

}
