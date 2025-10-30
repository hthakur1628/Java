import java.util.*;
public class Switch{
    public static void main(String [] args ){
        Scanner in = new Scanner(System.in);
        String fruit = in.next();
        switch(fruit){
            case "Mango":
            System.out.println("king");
            break;
            case "Apple":
            System.out.println("ROund");
            break;
            case "Orange" :
            System.out.println("good one ");
            break;
            default:
            System.out.println("please enter a valid number ");
         }

    }
}
