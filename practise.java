import java.util.Scanner;
// Do NOT change the class name
class practise {
    public static void main(String[] args) {
        // que to count the number of positive integer
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt(); // Read number of elements
        // int count = 0;        // Store count of positives
        // for (int i = 0; i < n; i++) {
        //     int val = sc.nextInt();
        //     if (val > 0) {
        //         count++;
        //     }
        // }
        // System.out.println(count);






        // que - find the numbers of vowels 
        // Scanner sc = new Scanner(System.in);
        // String s = sc.nextLine();
        // int count = 0 ;
        // s = s.toLowerCase();
        // for(int i=0 ; i<s.length(); i++){
        //     char ch = s.charAt(i);
        //     if(ch=='a' || ch=='i' || ch=='e' || ch =='o' || ch =='u'){
        //         count++;
        //     }
        // }
        // System.out.println(count);


        // que to find the sum of all odd digits 
        
        // int sum =0;
        // for(int i=0 ; i<val ; i++){
        //     int num = sc.nextInt();
        //     if(num %2 != 0){
        //         sum += num;
        //     }
        // }    
        // System.out.println(sum);


        // 
        
        // int count = 0;
        // while (scan.hasNext()) {
        //     scan.next();
        //     count++;
        // }
        // System.out.println(count);  
        
       // que to find the second largest element(for descending)
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Bubble sort in descending order
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Find the second largest unique element
        int first = arr[0];
        int second = -1;
        for (int i = 1; i < n; i++) {
            if (arr[i] != first) {
                second = arr[i];
                break;
            }
        }

        if (second == -1) {
            System.out.println("No second largest element");
        } else {
            System.out.println(second);
        }    
        
        // for ascending 
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int[] arr = new int[n];
        // for (int i = 0; i < n; i++) {
        //     arr[i] = sc.nextInt();
        // }

        // // Bubble sort in ascending order
        // for (int i = 0; i < n - 1; i++) {
        //     for (int j = 0; j < n - 1 - i; j++) {
        //         if (arr[j] > arr[j + 1]) { // ascending order
        //             int temp = arr[j];
        //             arr[j] = arr[j + 1];
        //             arr[j + 1] = temp;
        //         }
        //     }
        // }

        // // Find the second largest unique element
        // int first = arr[n - 1];
        // int second = -1;
        // for (int i = n - 2; i >= 0; i--) {
        //     if (arr[i] != first) {
        //         second = arr[i];
        //         break;
        //     }
        // }

        // if (second == -1) {
        //     System.out.println("No second largest element");
        // } else {
        //     System.out.println(second);
        // }
}

}
