import java.util.*;
public class strings {
    public static void main(String[] args){
        // strings object can't be changed they are just formed newly 
        // String name = "Himanshu";
        // System.out.println(name);
        // name = "Sneha";
        // System.out.println(name);


        // comparison
        // String a = "Hi";
        // String b = "Hi";

        // // == 
        // System.out.println(a==b);

        // when you only want to check the value only use the .equals method
        String name1 = new String("Kunal");
        String name2 = new String("Kunal");

        // System.out.println(name1==name2);

          
        // if only values 
        System.out.println(name1.equals(name2));

        // string object type 
        System.out.println(name1.charAt(0));

    }
}
