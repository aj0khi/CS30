
package Rectangle;
public class ComparableArea 
{
	public static void main(String[] args) 
	{
		Rectangle spot1 = new Rectangle(3,4);
		Rectangle spot2 = new Rectangle(4,4);
		
	if (spot1.compareTo(spot2) == 0) 
	{
		System.out.println("Objects are equal.");
	}
	else if (spot1.compareTo(spot2) < 0) 
	{
		System.out.println("spot1 is smaller than spot2.");
	} 
	else 
	{
		System.out.println("spot1 is larger than spot2.");
	}
	
	System.out.println(spot1);
	System.out.println(spot2);
	
	}
		
	

}

