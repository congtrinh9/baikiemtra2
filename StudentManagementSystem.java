import java.util.*;

public class StudentManagementSystem {
    public static void main(String[] args) {
        StudentManagement sm = new StudentManagement();
        Scanner sc = new Scanner(System.in);
        int c;

        do {
            System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Khởi tạo dữ liệu mẫu");
            System.out.println("2. Thêm sinh viên");
            System.out.println("3. Thêm khóa học");
            System.out.println("4. Đăng ký khóa học");
            System.out.println("5. Nhập điểm");
            System.out.println("6. Xem bảng điểm");
            System.out.println("7. Tìm kiếm sinh viên");
            System.out.println("8. Lọc & sắp xếp");
            System.out.println("9. Tính học phí");
            System.out.println("10. Nhập điểm tự động (đa luồng)");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            c = sc.nextInt(); sc.nextLine();

            try {
                switch (c) {
                    case 1 -> sm.initSampleData();

                    case 2 -> {
                        System.out.print("ID: "); String id = sc.nextLine();
                        System.out.print("Tên: "); String name = sc.nextLine();
                        System.out.print("Email: "); String email = sc.nextLine();
                        System.out.print("1.Full  2.Part: "); int t = sc.nextInt();
                        Student s = (t == 1)
                                ? new FullTimeStudent(id, name, email)
                                : new PartTimeStudent(id, name, email);
                        sm.addStudent(s);
                    }

                    case 3 -> {
                        System.out.print("ID môn: "); String cid = sc.nextLine();
                        System.out.print("Tên môn: "); String cname = sc.nextLine();
                        System.out.print("Số tín chỉ: "); int cr = sc.nextInt();
                        sm.addCourse(new Course(cid, cname, cr));
                    }

                    case 4 -> {
                        System.out.print("ID SV: "); String sid = sc.nextLine();
                        System.out.print("ID môn: "); String cid = sc.nextLine();
                        sm.enrollStudentToCourse(sid, cid);
                    }

                    case 5 -> {
                        System.out.print("ID SV: "); String sid = sc.nextLine();
                        System.out.print("ID môn: "); String cid = sc.nextLine();
                        System.out.print("Điểm: "); double d = sc.nextDouble();
                        sm.inputScore(sid, cid, d);
                    }

                    case 6 -> {
                        System.out.print("ID SV: ");
                        sm.printStudentScoreBoard(sc.nextLine());
                    }

                    case 7 -> {
                        System.out.print("Tên: "); String name = sc.nextLine();
                        System.out.print("GPA tối thiểu: "); double g = sc.nextDouble();
                        sm.searchStudent(name, g)
                                .forEach(s -> System.out.println(
                                        s.getId() + " | " + s.getName() + " | " + s.getGpa()));
                    }

                    case 8 -> {
                        System.out.println("1. GPA giảm dần");
                        System.out.println("2. Tên A-Z");
                        int o = sc.nextInt();
                        List<Student> list = (o == 1)
                                ? sm.sortByGpaDesc()
                                : sm.sortByNameAsc();
                        list.forEach(s ->
                                System.out.println(s.getName() + " | " + s.getGpa()));
                    }

                    case 9 -> {
                        System.out.print("ID SV: ");
                        Student s = sm.searchStudent(sc.nextLine()).orElseThrow();
                        System.out.println("Học phí: " + sm.calculateTuition(s));
                    }

                    case 10 -> sm.autoInputScoreMultiThread();
                }
            } catch (Exception e) {
                System.out.println("❌ " + e.getMessage());
            }

        } while (c != 0);
    }
}
