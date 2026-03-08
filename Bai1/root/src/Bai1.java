import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Nhap nam sinh: ");
            String input = sc.nextLine();
            int year = Integer.parseInt(input);
            if (year < 0) {
                System.out.println("Lỗi");
                return;
            } else {
                int age = 2026 - year;
                System.out.println("Tuoi: " + age);
            }
        }
        catch (NumberFormatException e) {
            System.out.println("Loi");
        }
        finally {
            sc.close();
            System.out.println("Thuc hien don dep tai nguyen trong finally");
        }
    }
}
