import java.util.Scanner;


class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

class User {
    String name;
    int age;

    User(String name, int age) throws InvalidAgeException {
        this.name = name;
        setAge(age);
    }

    void setAge(int age) throws InvalidAgeException {
        if (age < 0 || age > 120) {
            throw new InvalidAgeException("Tuoi khong hop le!");
        }
        this.age = age;
    }

    void display() {
        System.out.println(name + " - " + age);
    }
}
public class Bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Nhap ten: ");
            String name = sc.nextLine();

            System.out.print("Nhap tuoi: ");
            int age = Integer.parseInt(sc.nextLine());

            User u = new User(name, age);
            u.display();

        } catch (InvalidAgeException e) {
            System.out.println("Loi: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Tuoi phai la so!");
        }
    }
}