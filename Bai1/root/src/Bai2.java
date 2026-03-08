import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap tong so nguoi: ");
        int tong = sc.nextInt();

        System.out.print("Nhap so nhom: ");
        int soNhom = sc.nextInt();

        try {
            int soNguoiMoiNhom = tong / soNhom;
            System.out.println("Moi nhom co: " + soNguoiMoiNhom + " nguoi");
        }
        catch (ArithmeticException e) {
            System.out.println("Khong the chia cho 0!");
        }
        System.out.println("Chuong trinh van tiep tuc chay...");
    }
}