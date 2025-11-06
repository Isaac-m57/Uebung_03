package h3;

public class H3_main 
{
	static int max, fix, wartend;
	static boolean istVoll;
	public static void main(String[]args) 
	{
		max = 10;
		fix = 5;
	    wartend = 30;
		if(fix>=max) 
		{
			istVoll=true;
		}
		if(fix<max) 
		{
			istVoll=false;
		}
		while(!istVoll) 
		{
			if(wartend<=0) 
			{
				System.out.println("Es wurde jedem auf der Warteliste ein Platz zugeordnet.");	
				break;
			}
			if(fix==max) 
			{
				istVoll=true;
				System.out.println("Es wurden alle Fixplätze belegt.");
			}
			wartend = wartend -1;
			fix = fix -1;
		}
	}
}