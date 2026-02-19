package myFirst;

public class TestDemo {
	static int a = 1;
	{
		a = a + 1;
	}

	public static void main(String[] args) {
		TestDemo t1 = new TestDemo();
		TestDemo t2 = new TestDemo();
		TestDemo t3 = new TestDemo();
		TestDemo t4 = new TestDemo();
		TestDemo t5 = new TestDemo();
		TestDemo t6 = new TestDemo();
		System.out.println("count of a: "+a);
	}

}
