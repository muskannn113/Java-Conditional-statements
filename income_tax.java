
import java.util.*;
public class income_tax{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        float income= sc.nextFloat();
        float tax=0;
    
        if (income<500000){
            tax=0;
        }
        else if (500000<=income && income<=1000000){
            tax= income*0.20f;
        }
        else if (income>1000000){
            tax= income*0.30f;
        }
        System.out.println("Your tax is: "+String.format("%.2f",tax));
    }
}