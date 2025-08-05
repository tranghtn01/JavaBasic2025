package DemoColection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Democolections {
    public static void main (String[] args) {

        // Khai báo kiểu dữ liệu set
        // Không lưu được dứ liệu trùng lặp
        Set<String> menu = new HashSet<>();

        //Thêm dữ liệu
        menu.add("Dashboard");
        menu.add("Customer");
        menu.add("Project");
        menu.add("Tasks");
        menu.add("Confirm");
        menu.add("Exit");

        System.out.println("Các phần tử của Set");
        System.out.println("\t"  + menu + "\n");

        // Duyệt giá trị trong SET

        Iterator<String> itr = menu.iterator();
        while (itr.hasNext()) {

            System.out.println(itr.next() + "");
        }
            // Show set though for-each
            System.out.println();
            for (String obj :  menu ) {

                System.out.println(obj + ",");

            }

    }
}
