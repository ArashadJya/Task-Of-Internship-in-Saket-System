import java.util.Scanner;

 class CalculatorApplications {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);


      while (true){
          System.out.println("Please enter a first number");
          int num1=sc.nextInt();
          System.out.println("Please enter a second number");
          int num2=sc.nextInt();
          System.out.println("Please enter a operator (/,*,+,-)");
          String operater=sc.next();
          if (operater.equals("/")){
             try{
                 int div=num1/num2;
                 System.out.println("Division by "+num1+"and "+num2+"="+div);
             }
             catch (Exception e){
                 System.out.println("Divide can not by 0");
             }

          } else if (operater.equals("*")) {
              int mul=num1*num2;
              System.out.println("Multiplication of  "+num1+"and "+num2+"="+mul);
          }
          else if (operater.equals("+")) {
              int add=num1+num2;
              System.out.println("Addition of  "+num1+"and "+num2+"="+add);
          }
          else if (operater.equals("-")) {
              int sub=num1-num2;
              System.out.println("Subtraction of  "+num1+"and "+num2+"="+sub);
          }
          else{
              System.out.println("Invalid input");
          }

          System.out.println("if you want to continue please enter (y) otherwise (n)");
          String message=sc.next();
          if (message.equals("y")){
              continue;
          }
          else{
              break;
          }
      }


    }
}
