// create a class MathUtils with static method and use default references to:
// 1. add numbers
// 2. find maximum
// 3. check even / odd

class MathUtils{
    static int add(int a, int b){
        return a+b;
    
    }
    static int max(int a, int b){
        return (a>b) ? a:b;
    }
    static boolean is Even(int a){
        return a%2 == 0;
    }
}

 public class exmp{

 }






























// interface MathUtils  {
//         static int add(int a, int b){
//             return a+b;

//         }
//         static int max(int a, int b){
//             return (a>b) ? a : b;
//         }
//         static boolean isEven(int a){
//             return a%2 == 0;
//         }
// }
// public class exmp{
//     public static void main(String[] args) {
//         System.out.println("Addition:" + MathUtils.add(5,10));
//         System.out.println("Maximum: "+ MathUtils.max(20, 10));
//         System.out.println("Is Even: "+ MathUtils.isEven(10));
//     }
// }

