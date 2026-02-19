package myFirst;

public class Sbi {
	static int a = 123450;
	static int count = 0;
	{
		a++;
		count++;
	}
	String Username;
	int PhoneNo;
	int Balance = 500;
	int AccountNo;

	public static void main(String[] args) {
		System.out.println("**customer1**");
		Sbi s1 = new Sbi();
		s1.Username = "nikhitha";
		s1.PhoneNo = 1234567891;
		s1.AccountNo = 123450;
		System.out.println("Seial no=" + a);
		System.out.println("Name=" + s1.Username);
		System.out.println("PhoneNo=" + s1.PhoneNo);
		System.out.println("Balance=" + s1.Balance);
		System.out.println(s1.AccountNo);

		System.out.println("**customer2**");
		Sbi s2 = new Sbi();
		s2.Username = "kavya";
		s2.PhoneNo = 1234567892;
		s2.AccountNo = 123450;
		System.out.println("Seial no=" + a);
		System.out.println("Name=" + s2.Username);
		System.out.println("PhoneNo=" + s2.PhoneNo);
		System.out.println("Balance=" + s2.Balance);
		System.out.println(s2.AccountNo);
		System.out.println("**customer3**");
		Sbi s3 = new Sbi();
		s3.Username = "sandhya";
		s3.PhoneNo = 1234567893;
		s3.AccountNo = 123450;
		System.out.println("Seial no=" + a);
		System.out.println("Name=" + s3.Username);
		System.out.println("PhoneNo=" + s3.PhoneNo);
		System.out.println("Balance=" + s3.Balance);
		System.out.println(s3.AccountNo);
		System.out.println("**customer4**");
		Sbi s4 = new Sbi();
		s4.Username = "Honey";
		s4.PhoneNo = 1234567894;
		s4.AccountNo = 123450;
		System.out.println("Seial no=" + a);
		System.out.println("Name=" + s4.Username);
		System.out.println("PhoneNo=" + s4.PhoneNo);
		System.out.println("Balance=" + s4.Balance);
		System.out.println(s4.AccountNo);
		System.out.println("**customer5**");
		Sbi s5 = new Sbi();
		s5.Username = "Ram";
		s5.PhoneNo = 1234567895;
		s5.AccountNo = 123450;
		System.out.println("Seial no=" + a);
		System.out.println("Name=" + s5.Username);
		System.out.println("PhoneNo=" + s5.PhoneNo);
		System.out.println("Balance=" + s5.Balance);
		System.out.println(s5.AccountNo);
		System.out.println("Count=" + count);
	}

}
