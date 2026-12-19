package Practice;

public class Primitivetypes {
	// 1) int 2) byte 3)Short 4) long 5) char 6) Boolean
	// 7)double 8)float
	//

	public static void main(String[] args) {
		int a = 12;
		short s = 2;
		double b = 12.12;
	    char cd ='d';

		byte c = 12;
		float f = 12.3f;
		long l = 7385083205L;
		boolean istrue = true;
		if (a % 2 == 0) {
			System.out.println("a is even:" + istrue);
		} else {
			System.out.println("not even");
		}

		System.out.println("Double:" + b);
		System.out.println("Int:" + a);
		System.out.println("Float:" + f);
		System.out.println("Long:" + l);
		System.out.println("Byte:" + c);
		System.out.println("Short:" + s);
		System.out.println("Char:"+ cd);

	}
}
