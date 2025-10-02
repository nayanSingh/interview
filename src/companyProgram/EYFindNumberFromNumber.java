package companyProgram;
// Find the given number digit from number
public class EYFindNumberFromNumber {
	
		public static void main(String[] args) {
			  int n= 1234565;
				int input=5;
				int count=0;
			     while(n>0){
				 int r=n%10;
				   if(r==input){
				   count++;
				   }
				   n=n/10;
				 
				 }
			     System.out.println(count);
		}
	


}
