package myFirst;

public class Demo {
	static Demo d = new Demo();

	void main(String[] args) {
		System.out.println("main methopd started");
		Demo d = new Demo();
	}

	{
		System.out.println("instance block1");
	}
	static {
		System.out.println("static block");
	}
	{
		System.out.println("instasnce block2");
	}
}
