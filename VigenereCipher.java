
import java.util.Scanner;

public class VigenereCipher {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ", cipher = "", detxt = "", newKey = "";

        System.out.print("\nEnter the Plaintext (in CAPITAL without any spaces):");
        String txt = sc.nextLine();

        System.out.print("Enter Key(CAPITAL): ");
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
                            int d = j - l;

                            if (d < 0) {
                                d = d + 26;
                            } else {
                                d = d % 26;
                            }

                            detxt += alpha.charAt(d);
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
