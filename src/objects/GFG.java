package objects;

//Java program to find total  
//number of even-odd subarrays  
//present in given array  
class GFG { 
 static int countSubarrays(int[] A, 
         int N) { 
     int difference = 0; 
     int ans = 0;  
     int[] hash_positive = new int[N + 1]; 
     int[] hash_negative = new int[N + 1];  
     hash_positive[0] = 1; 
     for (int i = 0; i < N; i++) { 
         if ((A[i] & 1) == 1) { 
             difference++; 
         } else { 
             difference--; 
         } 
 
         if (difference < 0) { 
             ans += hash_negative[-difference]; 
             hash_negative[-difference]++; 
         }  
         else { 
             ans += hash_positive[difference]; 
             hash_positive[difference]++; 
         } 
     } 
     return ans; 
 } 

 // Driver code  
 public static void main(String[] args) { 
     int[] arr = new int[]{4,1,1,2}; 
     int n = arr.length; 

     // Printing total number  
     // of even-odd subarrays  
     System.out.println("Total Number of Even-Odd"
             + " subarrays are "
             + countSubarrays(arr, n)); 
 } 
} 
