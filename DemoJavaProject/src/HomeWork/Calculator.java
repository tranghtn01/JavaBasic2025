package HomeWork;

public class Calculator {
   int c = 3;
   int d = 2;
   float z = 1.5f;
   float w = -1.5f;
   static int e = 10;
   static int f = 2;
   static float p = 2.0f;
   static float q = 1.5f;

    public static void main (String[] args) {
    int a = 2;
    int b = 5;
    float  x =  0.5f;
    float  y = 0.5f;
    float  z = 0.5f;


        System.out.println("Tổng số 2 số nguyên là :" + (a+b));
        System.out.println("Tích của 2 số thực là :" + (x*y));


    Calculator tong = new Calculator();
    Calculator tich = new Calculator();

        System.out.println("Tổng 2 số nguyên là :"+ (tong.c + tong.d));
        System.out.println("Tích 2 số thực là :"+ (tich.c * tich.w));


        System.out.println("Tổng 2 số nguyên là :" + (e+f));
        System.out.println("Tích  2 số thực là :" + (p*q));

}
}
