package course1;

import java.util.List;

public class UseCourse1 {

	public static void main (String[] args)
	{
		/*System.out.println("Hello World");
		System.out.println(3+3);
		testMethod("Test", 1);
		System.out.println(recursion(10));
		System.out.println(fibo(1));
		
		TestClass testClass = new TestClass();
		TestClass testClass1 = new TestClass(15);

		System.out.println(testClass.x);
		System.out.println(testClass1.x);

		
		List<Integer> listNumbers = List.of(1, 2,3,4,5,6,7,8,9,10);
		
		
		int sum = listNumbers.stream().reduce(0,  Integer::sum) +5;
		
		System.out.println(sum);
		
		
		Integer s2 = 10_00;
		
		System.out.println(s2.toString());*/
		
		
		int a = 2; //10
		System.out.println(Integer.toBinaryString(a));
		int b = ~a;//-11 -> bit flipping
		int c = a^b;// -01
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		
	}
	
	
	static void testMethod(String fname, int arg)
	{
		System.out.println("testMethod"+ fname);
	}
	
	
	//Rappel fibo
	static int fibo(int n)
	{
		if(n == 0)
			return 0;
		if(n>2)
		{
			return fibo(n-1) + fibo(n-2);
		}else {
			return 1;
		}
		
	}
	//Rappel récursion
	static int recursion(int k)
	{
		if(k>0)
		{
			return k + recursion(k-1);
		}else
		{
			return 0;
		}
	}
}
