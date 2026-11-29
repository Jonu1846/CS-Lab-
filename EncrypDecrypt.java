
import java.util.Scanner;

public class EncrypDecrypt {

    static void encrypt(char password[], int key) {
        for (int i = 0; i < password.length; i++) {
            password[i] = (char)(password[i] - key);
        }
    }

    static void decrypt(char password[], int key) {
        for (int i = 0; i < password.length; i++) {
            password[i] = (char)(password[i] + key);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the password:");
        char password[] = sc.nextLine().toCharArray();

        System.out.println("Password = " + new String(password));

        encrypt(password, 0xFACA);

        System.out.print("Encrypted value = ");
        for (int i = 0; i < password.length; i++) {
            System.out.printf("%04X ", (int)password[i]);
        }
        System.out.println();

        decrypt(password, 0xFACA);

        System.out.println("Decrypted value = " + new String(password));

        sc.close();
    }
}
