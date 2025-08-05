package DieuKienIfElse;

public class DemoSwitchCase {
    public static void main(String[] args) {
                int number = 20;

                switch (number) {
                    case 10:
                        System.out.println("10");
                        break; // nếu có kết quả in ra và dừng luôn không kiểm tra điều kiện bên dứoi nữa
                    // nếu không có vẫn chạy kiểm tra nếu gặp break thì in all những thằng chưa dc break
                    case 20:
                        System.out.println("20");
                        break;
                    case 30:
                        System.out.println("30");
                        break;
                    default:
                        System.out.println("Not in 10, 20 or 30");
                }

                //Hàm toLowerCase() dùng chuyển chuỗi về chữ thường
               // Hàm toUpperCase() dùng chuyển chuỗi về chữ hoa
               //Hàm trim() dùng để cắt bỏ khoảng trắng 2 đầu chuỗi

                String broswer = "Chrome";
                switch  (broswer.toUpperCase()) {
                    case "Chrome":
                        System.out.println("Chạy với trình duyệt Chrome");
                        //break;
                        case "Firefox":
                            System.out.println("Chạy với trình duyệt Firefox");
                            //break;
                            case "IE":
                                System.out.println("Chạy với trình duyệt IE");
                                //break;
                                case "Safari":
                                    System.out.println("Chạy với trình duyệt Safari");
                                    //break; // nếu không có break thì vẫn in ra
                                    case "Opera":
                                        System.out.println("Chạy với trình duyệt Opera");
                                    default:
                                    System.out.println("Chạy test với trình duyệt Chrome mặc định");
                                    break;
                }
            }
        }

