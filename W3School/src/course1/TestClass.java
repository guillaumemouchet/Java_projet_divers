package course1;

public class TestClass {

	int x;
	
	
	
	
	public TestClass(int x)
	{
		this.x = x;
	}
	
	public TestClass()
	{
		this(10);
	}
	@Override
	public String toString()
	{
		return x + " is not null";
	}
} 
