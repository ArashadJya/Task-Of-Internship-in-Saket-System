import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("This is temperature converter program");
        System.out.println();
        System.out.println("if you want to convert to Fahrenheit to celcius enter F and celcius to Fahrenheit enter C  ");
        String input=sc.next();
        if (input.equals("F")){
            System.out.println("Enter a temperature in Fahrenheit ");
            int fanhenhiet=sc.nextInt();
            float celcius=((fanhenhiet-32)*5)/9;
            System.out.println("Temperature in celcius is "+celcius);
        } else if (input.equals("C")) {

            System.out.println("Enter a temperature in celcius ");
            int celcius=sc.nextInt();
            float fanhenhiet=(celcius*9/5)+32;
            System.out.println("Tempereture in Farhenheit is = "+fanhenhiet);
        }
        else{
            System.out.println("invalid input");
        }

    }
}
