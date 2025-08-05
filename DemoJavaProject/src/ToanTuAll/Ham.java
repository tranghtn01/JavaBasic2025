package ToanTuAll;

import org.w3c.dom.ls.LSOutput;

public class Ham {

    public double sum;
    public double res;

// Hàm không trả về có nghĩa là khi có kết quả nó chỉ in ra thôi chứ k tiếp tục thực hiện phép tính lúc in
    public void cong2So(){
        int a = 5;
        int b = 10;
        sum = a + b;
        System.out.println(sum);
    }
// Hàm có tham số
    public void cong2So(int number1, int number2){
        //int a = number1;
        //int b = number2;
        System.out.println(number1+number2);
    }

    public void loginCRM(){
        System.out.println("Navigate to URL");
        System.out.println("Enter email and password");
        System.out.println("Click Login button");
        System.out.println("Verify login success");


    }

// Hàm có trả về có thể thực hiện thêm phép tính lúc in
    public double nhan2So() {
        int a = 5;
        int b = 10;
        res = a * b;
        return res;
    }
        public long nhan3So ( int a, int b, int c){
            return a * b * c;
        }

    public static void main(String[] args) {
    Ham ham = new Ham();
    ham.cong2So(); ;// hàm cộng này thì đã in ở trên rồi nên chỗ này không cần in ra nữa
        // trong hàm void là phải xử lý in ra giá trị hoặc gán giá trị trong hàm

    ham.nhan2So(); // chỗ này vẫn tính toán bt nhưng k in ra, nếu muốn in thì in trước return
        System.out.println(ham.nhan2So() + 5);
    ham.loginCRM();
    ham.cong2So(20, 50);
    // ham.nhan3So(2, 3, 4); chỗ này chỉ tính toán chứ không in ra, dùng sout để in nhé
        System.out.println(ham.nhan3So(2, 3, 4));


    }

}
