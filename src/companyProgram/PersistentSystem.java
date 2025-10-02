package companyProgram;

// Persistent System
public class PersistentSystem {
		
		public static void main(String[] args) {
			System.out.println(21%10);
			System.out.println(21/10);
			System.out.println(skipByNumber("Persistant",2));
			System.out.println(getOrdinal(22));
		}
		
		
		
		
		///Question 1
		public static String skipByNumber(String str, int skipCount) {
			String []arr=str.split("");
			String result="";
			for(int i=0;i<arr.length;i=i+skipCount+1) {
				result=result+arr[i];
			}
			return result;
		}
		
		
		///Question 2
		public static String getOrdinal(int num) {
			
			if(num>3&&num<21)
				return num+"th";
			else  {
				switch (num%10) {
				case 1: {
					return num+"st";
				}
				case 2: {
					return num+"nd";
				}
				case 3: {
					return num+"rd";
				}
				default:
					return num+"th";
				}
			}
			
		}

	}



