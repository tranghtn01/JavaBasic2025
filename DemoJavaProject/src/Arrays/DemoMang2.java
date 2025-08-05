package Arrays;

public class DemoMang2 {
    public static void main(String[] args) {

        // Khai báo và gán giá trị
        int number2[] = {5, 4, 3, 33, 23, 12};
         number2[2] = 100;

        System.out.println("Length : " + number2.length);

         for  (int i = 0; i < number2.length; i++) {
             System.out.print(number2[i]);
         }

    }
}
