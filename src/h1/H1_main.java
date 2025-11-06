package h1;

public class H1_main 
{
	static double guthaben, monEingang;
	static int rating;
	static boolean warnhinweis, negativ;
	public static void main(String[]args) 
	{
		guthaben = -100;
		monEingang = 200;
		rating = -2;
		
		if(guthaben<0) 
		{
			negativ = true;
		}
	    if(guthaben>=0) 
		{
			negativ = false;
		}
		else if(guthaben>0) 
		{
			rating = rating +3;
		}
		else if(guthaben==0) 
		{
			rating = rating +2;
		}
		else if(guthaben<0 && Betrag(monEingang)>=Betrag(guthaben)) 
		{
			rating = rating + 1;
		}
		else if(guthaben<0 && Betrag(monEingang)<Betrag(guthaben)) 
		{
			rating = rating -1;
		}
		else if(guthaben<0 && Betrag(monEingang)<Betrag(guthaben) && rating<0) 
		{
			warnhinweis = true;
		}
		else 
		{
			warnhinweis = false;
		}
		System.out.println("Der Wert von negativ ist "+ negativ);
		System.out.println("Der Wert vom rating ist "+ rating);
		System.out.println("Der Wert von warnhinweis ist "+warnhinweis);
	}
	static double Betrag(double x) 
	{
		if(x<0) 
		{
			x = x*(-1);
			return x;
		}
		else 
		{
			return x;
		}
	}
}
