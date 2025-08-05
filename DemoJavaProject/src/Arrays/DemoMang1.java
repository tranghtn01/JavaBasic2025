package Arrays;

public class DemoMang1 {
    public static void main(String[] args) {

        // Khai báo mảng rỗng, chưa mang gái trị
        int number1[] = new int[15];

        // Gán giá trị cho mảng
        number1[0] = 40;
        number1[1] = 50;
        number1[2] = 60;
        number1[3] = 70;
        number1[4] = 80;

        System.out.println("Độ dài mảng: " + number1.length);

        // Duyệt mảng để lấy giá trị ra
        for (int i = 0; i < number1.length; i++) {
            System.out.print(number1[i]);
        }
        System.out.println("==================");
        for (int number: number1) {
            System.out.print(number);
        }
        }
    }

