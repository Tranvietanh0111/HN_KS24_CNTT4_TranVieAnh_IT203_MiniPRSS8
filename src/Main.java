import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = null;
        int n = 0;

        do {
            System.out.println("\nQUẢN LÝ ĐIỂM SINH VIÊN");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. Hiển thị danh sách sinh viên");
            System.out.println("3. Tìm kiếm sinh viên theo Học lực");
            System.out.println("4. Sắp xếp theo học lực giảm dần");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("nhập số lượng sinh viên: ");
                    n=Integer.parseInt(sc.nextLine());
                    students = new Student[n];
                    for (int i = 0; i < n; i++) {
                        System.out.println("\nsinh viên thứ " +(i + 1)+ ":");
                        String id;
                        while (true) {
                            System.out.print("Nhập mã SV(B24xxxxxxx): ");
                            id = sc.nextLine();
                            if (id.startsWith("B24") && id.length() == 10) break;
                            System.err.println("Mã SV không đúng định dạng");
                        }
                        System.out.print("Nhập tên: ");
                        String name = sc.nextLine();
                        System.out.print("Nhập điểm: ");
                        double score = Double.parseDouble(sc.nextLine());
                        students[i] = new Student(id, name, score);
                    }
                    break;
                case 2:
                    if (students == null) System.out.println("danh sách trống");
                    else {
                        for (Student s : students) System.out.println(s);
                    }
                    break;
                case 3:
                    System.out.print("Nhập loại học lực cần tìm (Gioi/Kha/Trung Binh): ");
                    String rankQuery = sc.nextLine();
                    boolean found = false;
                    for (Student s : students) {
                        if (s.getRank().equalsIgnoreCase(rankQuery)) {
                            System.out.println(s);
                            found = true;
                        }
                    }
                    if (!found) System.out.println("Không tìm thấy sinh viên xếp loại:" + rankQuery);
                    break;
                case 4:
                    for (int i = 0; i < n - 1; i++) {
                        for (int j = i + 1; j < n; j++) {
                            if (students[i].getScore() < students[j].getScore()) {
                                Student temp = students[i];
                                students[i] = students[j];
                                students[j] = temp;
                            }
                        }
                    }
                    System.out.println("Đã sắp xếp");
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }while (true);
    }
}