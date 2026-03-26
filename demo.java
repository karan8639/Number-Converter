import java.util.*;

public class demo {
	
	public static boolean isprime(int num){
		
	if(num%2==0 || num%3==0){
		
		
		return false;
		
			
		}else{
			
			return true;
		}
		
		
	}
	
	public static void main (String[] args) {
		Scanner input= new Scanner(System.in);
		
		
		for(int i=0;i<1000;i++){
		
		      
		
	if(isprime(i))System.out.println(i);
		
		
		
    }
	}
}

