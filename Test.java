import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so luong sach muon nhap: ");
        int n = sc.nextInt();
        sc.nextLine(); // doc bo dong newline

        // Tao mang de luu danh sach sach
        Sach[] dsSach = new Sach[n];

        // Nhap thong tin cho tung sach
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap thong tin sach thu " + (i + 1) + " ---");
            dsSach[i] = new Sach();
            dsSach[i].nhapThongTin();
        }

        // Hien thi thong tin tat ca cac sach
        System.out.println("\n===== DANH SACH CAC SACH =====");
        for (int i = 0; i < n; i++) {
            dsSach[i].hienThiThongTin();
        }
    }
}
