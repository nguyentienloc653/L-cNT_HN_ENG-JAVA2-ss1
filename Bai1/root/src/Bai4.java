import java.io.IOException;

public class Bai4 {
    static void saveToFile() throws IOException {
        throw new IOException("Loi ghi file");
    }

    static void processUserData() throws IOException {
        saveToFile();
    }

    public static void main(String[] args) {

        try {
            processUserData();
        } catch (IOException e) {
            System.out.println("Da bat loi: " + e.getMessage());
        }
        System.out.println("Chuong trinh van chay");
    }
}
