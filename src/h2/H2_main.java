package h2;

public class H2_main 
{
	static int Jahr;
	static boolean schalt;
	public static void main(String[]args) 
	{
		Jahr = 2000;
		if(Jahr%100==0) 
		{
			int x = Jahr/100;
			if(x%4==0) 
			{
				schalt = true;
			}
			else 
			{
				schalt = false;
			}
		}
		else if(Jahr%4==0) 
		{
			schalt = true;
		}
		else 
		{
			schalt = false;
		}
		if(schalt==true) 
		{
			System.out.println(Jahr+" ist ein Schaltjahr.");
			
		}
		else 
		{
			System.out.println(Jahr +" ist kein Schaltjahr.");
		}
	}
}
