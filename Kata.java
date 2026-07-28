
public class Kata {

//question 1 isEven(integer)
   public static boolean isEven(int a) {
      int evenNumber = a;   
      if (a % 2 == 0) {
            return true;
        }
        return false;
   }
       


//question 3 subtract(integer)

     public static int subtract(int a, int c){
        int difference = a - c;
       if(a > c){
       return a - c;
       }
       return c - a;                        

   }


//question 4 divide(integer)
    public static float division(int a, int b) {
       if(b == 0){
       return 0;
       }
       return a / b; 
   }

             

        

//question 7 isPalindrome(integer)
   public static boolean isPalindrome(int a, int b, int c, int d, int e){  
        if(a == e && b == d){
            return true;
        }
            return false;
    }   


//Question 6 isSquare(integer)
    public static boolean isSquare(int a){   
       for(int counter = 0; counter * counter <= a; counter ++){
            if(counter * counter == a){
                return true;

           }
       }
                return false;

    }


//Question 8 factorialOf(integer)
    public static long factorialOf(int a){
        long factorial = 1;
        for(int count = 1; count <= a; count ++){
         factorial = factorial * count;   

       }       
           return factorial;       
   }

        
//Question 9 squareOf(integer)
    public static long squareOf(int a){
        int square = a * a;
       return a * a;
   }









    public static void main(String [] args) {
        boolean evenNumberReturn = isEven(7);
        System.out.printf("the result for the return is: %s%n", evenNumberReturn);



        int differenceResult = subtract(7, 3);
        System.out.printf("the result of the return difference is: %s%n", differenceResult);


        float quotientResult = division(20, 0);
        System.out.printf("the quotient of the integer is : %s%n",quotientResult);
    


       boolean isSquareResult = isSquare(25);
       System.out.println(isSquareResult);

        boolean isPalindromeResult = isPalindrome(5,4,1,4,5);
        System.out.println(isPalindromeResult);


        long factorialResult = factorialOf(5);
        System.out.println(factorialResult);
    
         long squareResult = squareOf(5);
         System.out.println(squareResult);

    }

}






























