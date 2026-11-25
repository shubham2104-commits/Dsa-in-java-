import java.util.Scanner;

public class recursion {
        // static void printnto1(int n){
        //     if (n ==1){
        //         System.out.println(1);
        //         return;
        //     }
        
        //     System.out.println(n);
        //      printnto1(n-1);
        // }

//  static void  Print1ton(int n) {
//      if (n == 1) {
//          System.out.println(n);
//          return;
//      } 
//          Print1ton(n - 1);
//          System.out.println(n);
     
//  }

// static int factorial(int n){
//     if (n == 1){
       
//         return 1;
//     }
//     return n * factorial(n-1);
//   }

  //  static int fib( int n){
  //   if ( n == 0 || n == 1){
  //     return 1;
  //   }
  //   return fib(n - 1) + fib(n-2);
  //  }

  // print even numbers from 1 to n using recursion
//   static void printEvenNumbers(int n) {
//     if (n <= 0) {
//         return;
//     }
//     printEvenNumbers(n - 1);
//     if (n % 2 == 0) {
//         System.out.println(n);
//     }
// }

// print odd numbers from 1 to n using recursion
// static int printoddnumbers(int n) {
//     if (n <= 0) {
//         return 0;
//     }
//     printoddnumbers(n - 1);
//     if (n % 2 != 0) {
//         System.out.println(n);
//     }
//     return 0;
//   }
//   calculata sum of digits 0of integer n

// static int sumofdigits(int n) {
//     if (n == 0 ) {
//         return 0;
//     }
//     return n % 10 + sumofdigits(n / 10);
//   }

//   // count the number of digits in an integer n
//   static int countdigits(int n) {
//     if (n == 0) {
//         return 0;
//     }
//     return 1 + countdigits(n / 10);
//   }
//   calculate p^q using recursion
// static int power(int p , int q){
//   if (q==0) return 1;
//   return p * power(p , q-1);
//   }

// static int power(int p , int q){
//   if (q==0) return 1;
//     int ans =  power(p , q/2);
//     if ( q%2==0){
//       return power(p, q/2) * power(p,q/2);
//     }else return p * power(p, q/2) * power(p,q/2);
// }

// Printing k muiltiples of num n

// static void multiples(int n , int k){
//   if ( k == 1) {
//    System.out.println( n);
//    return ;
//   }

//   multiples(n, k-1);

//   System.out.println(n*k);
// }

// calculate sum of series of n natural numbers
// static int sum(int n){

//   if (n ==0){

//   return 0;
//   }

//   return  sum(n-1) + n ;
  
  
// }

//  calculate alternate sum of series of n natural numbers
// static int sum(int n){ 
//   if (n ==0){
//     return 0;
//   }
//   if (n%2==0){
//     return sum(n-1) - n;
//   }else{
//     return sum(n-1) + n;
//   }
// }
// static int sum(int n){
//   if (n == 0){
//     return 0;
//   }
//   return sum(n - 1) + n;
// }
  //  sum of squares of first n natural numbers
//   static int  squaresum(int n) {
//     if (n == 0) {
//         return 0;
//     }
//     return n*n + squaresum(n-1);
//   }
//  sum of numbers between a and b

// static int sumab( int a , int b){
//    if ( a >b){
//     return 0;
//    }
//    return a + sumab(a+1, b);
// }

// count the no of digits in a number n
// static int count(int n){
//   if (n == 0){
//     return 0;
//   }
//   return 1 + count(n/10);
// }

//  find the largest digit in a number n
// static int largestdigit(int n){
//   if (n == 0){
//     return 0;
//   }
//   int max = largestdigit(n/10);
//   return Math.max(max, n%10);
//  }

// find the smallest digit in a number n
// static int smallestdigit(int n){
//   if(n==0){
//     return 9;
//   }
//   int min = smallestdigit (n/10);
//   return Math.min(min, n%10);
// }

//  count the no of occurances of a digit d in a number n
// static int countdigit(int a , int d){
//   if (a == 0){
//     return 0;
//   }
//   if (a%10 == d )
//   return 1 + countdigit(a/10, d);
//   else return countdigit(a/10, d);
// }

//  sum of digits 
// static int sumofdigits(int n){
//   if (n==0){
//     return 0;
//   }
//   return n%10 + sumofdigits(n/10);
// }

//  reverse a number 
static int reverse(int n, int rev) {
    if (n == 0) {
        return rev;
    }
    return reverse(n / 10, rev * 10 + n % 10);
}
public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
   int n = sc.nextInt();
  //  int d = sc.nextInt();


  //  int k = sc.nextInt();
    //  Print1ton(n);
    // printnto1(n);
  //  System.out.println(factorial(n));
  // System.out.println(fib(n));      print the nth fibonnci number
  // for ( int i = 0; i<n ; i++){
  //  System.out.println(fib(i));     print the fibonnci serius till n
  // printEvenNumbers(n);
  // printoddnumbers(n);
  // System.out.println(sumofdigits(n));
  // System.out.println(countdigits(n));
  // System.out.println(power(2,3));
  // multiples(n, k);
  
  System.out.println(reverse(n));
  sc.close();
  }
}
