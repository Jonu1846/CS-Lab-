
import java.util.Scanner;

public class VC2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ", cipher = "", detxt = "", newKey = "";

        System.out.print("\nEnter the Plaintext: ");
        String txt = sc.nextLine();

        System.out.print("Enter Key: ");
        String key = sc.nextLine();

        for (int i = 0; i < txt.length(); i++) {
            newKey += key.charAt(i % key.length());
        }

        for (int i = 0; i < txt.length(); i++) {
            char ch = txt.charAt(i);
            char k = newKey.charAt(i);

            for (int j = 0; j < 26; j++) {
                if (alpha.charAt(j) == ch) {
                    for (int l = 0; l < 26; l++) {
                        if (alpha.charAt(l) == k) {
                            cipher += alpha.charAt((j + l) % 26);
                            break;
                        }
                    }
                    break;
                }
            }
        }

        System.out.println("Encrypted text: " + cipher);

        for (int i = 0; i < cipher.length(); i++) {
            char ch = cipher.charAt(i);
            char k = newKey.charAt(i);

            for (int j = 0; j < 26; j++) {
                if (alpha.charAt(j) == ch) {
                    for (int l = 0; l < 26; l++) {
                        if (alpha.charAt(l) == k) {
                            detxt += alpha.charAt(((j - l) % 26 + 26) % 26);
                            break;
                        }
                    }
                    break;
                }
            }
        }

        System.out.println("Decrypted Text: " + detxt);
        sc.close();
    }
}
