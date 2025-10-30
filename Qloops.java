import java.util.*;
public  class Qloops{
    public static void main(String[] args ) {
    Scanner in = new Scanner(System.in);

    // int a = in.nextInt();
    // int b = in.nextInt();
    // int c = in.nextInt();

    // // int max = a;
    // // if(b>max) max=b;
    // // if(c>max) max=c;
    // // System.out.println( max);

    // int max = Math.max(c,Math.max(a,b));
    // System.out.println(max);

  
  
  
    // que chec kthe the number of upper and lower case 

    // agr humne index btna ho to uske lie string ma 
    // String word = "hello";
    // System.out.println(word.charAt(0));
    
   

    // //qye - if the alphabet is in upper or lower case 
    // char ch = in.next().trim().charAt(0);

    //     if(ch >= 'a' && ch<='z'){
    //         System.out.println("lowercase");
    //     }
    //     else{
    //         System.out.println("Uppercase");
    //     }
    
// //    que - to check the occurance of a specific number in the digits 
//     int n = in.nextInt();
//         int count = 0;
//         while(n>0){
//            int rem = n%10;
//         //    % ye vla part last digit nikalta ha to check if its same 
//            if(rem==5){
//             count++;
//            }
//            n /= 10 ;
//         //    this part remove the last digit 

//         }
//         System.out.println(count);

        int n = in.nextInt();
        int ans = 0;
       while(n>0){
        int rem = n % 10;
        n /= 10;
        ans = ans * 10 + rem ;
       }
       System.out.println(ans);

            
        
        
    
}
}

  