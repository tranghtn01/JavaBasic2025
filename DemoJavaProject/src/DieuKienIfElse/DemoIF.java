package DieuKienIfElse;

public class DemoIF {
   public static void main(String[] args) {
       int  age = 20;String address = "Hà Nội";
       String header = "Login CMS Page";

       // So sánh bằng trong chuỗi dùng hàm equales() ; nếu số dùng dấu =
       // so sánh chứa trong chuỗi dùng hàm contains()
       if ( (age > 18) && address.equals ("Hà Nội"))
       {
           System.out.println("Được đi Nghĩa vụ");
       }

       if (header.contains("CMS")){

           System.out.println("Đã đến được trang Login");
       }


   }

}
