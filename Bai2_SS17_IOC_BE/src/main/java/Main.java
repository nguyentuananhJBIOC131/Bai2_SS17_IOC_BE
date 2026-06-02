import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskManagement manager = new TaskManagement();

    public static void main(String[] args) {
        while (true) {
            System.out.println("HE THONG QUAN LY TO-DO LIST");
            System.out.println("1. Them cong viec");
            System.out.println("2. Liet ke danh sach cong viec");
            System.out.println("3. Cap nhat trang thai cong viec");
            System.out.println("4. Xoa cong viec");
            System.out.println("5. Tim kiem cong viec theo ten");
            System.out.println("6. Thong ke cong viec");
            System.out.println("0. Thoat chuong trinh");
            System.out.print("Nhap lua chon cua ban (0-6): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": handleAddTask(); break;
                case "2": manager.listTasks(); break;
                case "3": handleUpdateTask(); break;
                case "4": handleDeleteTask(); break;
                case "5": handleSearchTask(); break;
                case "6": manager.taskStatistics(); break;
                case "0":
                    System.out.println("Da dong ket noi. Tam biet!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Loi: Lua chon khong hop le! Vui long chon lai.");
            }
        }
    }

    private static void handleAddTask() {
        try {
            System.out.print("Nhap ten cong viec: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) throw new Exception("Ten cong viec khong duoc de trong!");

            String status = chooseStatus();
            manager.addTask(name, status);
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    private static void handleUpdateTask() {
        try {
            System.out.print("Nhap ID cong viec can cap nhat: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.println("Chon trang thai moi:");
            String status = chooseStatus();

            manager.updateTaskStatus(id, status);
        } catch (NumberFormatException e) {
            System.out.println("Loi: ID cong viec phai la so nguyen!");
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    private static void handleDeleteTask() {
        try {
            System.out.print("Nhap ID cong viec can xoa: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            manager.deleteTask(id);
        } catch (NumberFormatException e) {
            System.out.println("Loi: ID cong viec bat buoc phai la so nguyen!");
        }
    }

    private static void handleSearchTask() {
        System.out.print("Nhap ten cong viec can tim: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Tu khoa khong duoc de trong!");
            return;
        }
        manager.searchTaskByName(name);
    }

    // Ham ho tro chon trang thai de nguoi dung khong can go tay
    private static String chooseStatus() throws Exception {
        System.out.println("1. Chua hoan thanh");
        System.out.println("2. Da hoan thanh");
        System.out.print("Chon trang thai (1 hoac 2): ");
        String choice = scanner.nextLine().trim();

        if (choice.equals("1")) return "Chua hoan thanh";
        if (choice.equals("2")) return "Da hoan thanh";
        throw new Exception("Trang thai khong hop le! Phai chon 1 hoac 2.");
    }
}