package MyPkg;

public class Prime {
	

	static boolean isprime(int n)
	{
		 int count=0;
		for(int i=2;i<=n/2;i++)
		{
			if(n%i==0)
			{
				count++;
				break;
				
			}
		}
		
		if(count==0)
			return true;
		else
			return false;
	}

   public static void main(String[] args) {
	int m=1;
	int n=100;
	//int m=Integer.parseInt(args[0]);
	//int n=Integer.parseInt(args[1]);
	int val=0;
	for(int i=m;i<=n;i++)
	{ 
		boolean b=isprime(i);
		if(b==true){
			val++;
			
		System.out.println(i+"\t"+b);
		}
	}
	System.out.println(val+"the total prime odd no's are");
}	
}



