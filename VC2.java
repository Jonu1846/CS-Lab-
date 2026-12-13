
import java.util.Scanner;

public class VC2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String alp = "ABCDEFGHIJKLMNOPQRSTUVWXYZ", citxt = "", d = "", newKey = "";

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
                if (alp.charAt(j) == ch) {
                    for (int l = 0; l < 26; l++) {
                        if (alp.charAt(l) == k) {
                            citxt+= alp.charAt((j + l) % 26);
                            break;
                        }
                    }
                    break;
                }
            }
        }

        System.out.println("Encrypted text: " + citxt);

        for (int i = 0; i < citxt.length(); i++) {
            char ch = citxt.charAt(i);
            char k = newKey.charAt(i);

            for (int j = 0; j < 26; j++) {
                if (alp.charAt(j) == ch) {
                    for (int l = 0; l < 26; l++) {
                        if (alp.charAt(l) == k) {
                            d += alp.charAt(((j - l) % 26 + 26) % 26);
                            break;
                        }
                    }
                    break;
                }
            }
        }

        System.out.println("Decrypted Text: " + d);
        sc.close();
    }
}
