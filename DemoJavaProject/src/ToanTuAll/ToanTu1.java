package ToanTuAll;

public class ToanTu1 {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;
        int c = 5;
        double d,e,f;
        d = e = f = 0;

// Toán tử số học
        System.out.println("a / b = " + a / b);
        System.out.println("a % c = " + a % b);
        System.out.println(a++); //a = a + 1 chỗ này chưa in được giá trị a mà đang thực hiện phép tính a ++
        System.out.println(a); // In ra kết quả của a sau khi thực hiện phép tính
        System.out.println(a += 5);
        // a sau khi đã in thì phép tính sau sẽ được tính từ thời điểm dc in ví dụ chỗ này sẽ là a = a++ rồi mới + 5

// Toán tử so sánh
        System.out.println("So sánh a > b :  " + (a > b));
        System.out.println((a > b) && (b > c));
        System.out.println("Kết quả so sánh là : " + ((a > b) || (b > c)));
        System.out.println(a > b || b > c || a > c || b < c);

        System.out.println((a < b) && (b > c) || (a < b) && (b < c));

    }
}
