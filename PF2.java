
import java.util.Scanner;

public class PF2{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char matrix[][] = new char[5][5];

        System.out.print("Enter keyword: ");
        String key = sc.nextLine();

        int count = 0;

        // Creating matrix using keyword
        for (int i = 0; i < key.length(); i++) {

            char ch = key.charAt(i);

            if (ch == 'J')
                ch = 'I';

            boolean found = false;

            for (int r = 0; r < 5; r++) {
                for (int c = 0; c < 5; c++) {
                    if (matrix[r][c] == ch)
                        found = true;
                }
            }

            if (!found && count < 25) {
                matrix[count / 5][count % 5] = ch;
                count++;
            }
        }

        // Filling remaining alphabets
        for (char ch = 'A'; ch <= 'Z'; ch++) {

            if (ch == 'J')
                continue;

            boolean found = false;

            for (int r = 0; r < 5; r++) {
                for (int c = 0; c < 5; c++) {
                    if (matrix[r][c] == ch)
                        found = true;
                }
            }

            if (!found && count < 25) {
                matrix[count / 5][count % 5] = ch;
                count++;
            }
        }

        // Display matrix
        System.out.println("Playfair Matrix:");

        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                System.out.print(matrix[r][c] + " ");
            }
            System.out.println();
        }

        System.out.print("Enter plaintext: ");
        String plaintext = sc.nextLine();

        String prepared = "";

        // Preparing plaintext
        for (int i = 0; i < plaintext.length();) {

            char a = plaintext.charAt(i);

            if (a == 'J')
                a = 'I';

            if (i + 1 < plaintext.length()) {

                char b = plaintext.charAt(i + 1);

                if (b == 'J')
                    b = 'I';

                if (a == b) {
                    prepared += a;
                    prepared += 'X';
                    i++;
                } else {
                    prepared += a;
                    prepared += b;
                    i += 2;
                }

            } else {
                prepared += a;
                prepared += 'X';
                i++;
            }
        }

        // Encryption
        String encrypted = "";

        for (int i = 0; i < prepared.length(); i += 2) {

            char a = prepared.charAt(i);
            char b = prepared.charAt(i + 1);

            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;

            for (int r = 0; r < 5; r++) {
                for (int c = 0; c < 5; c++) {

                    if (matrix[r][c] == a) {
                        r1 = r;
                        c1 = c;
                    }

                    if (matrix[r][c] == b) {
                        r2 = r;
                        c2 = c;
                    }
                }
            }

            if (r1 == r2) {
                encrypted += matrix[r1][(c1 + 1) % 5];
                encrypted += matrix[r2][(c2 + 1) % 5];
            }

            else if (c1 == c2) {
                encrypted += matrix[(r1 + 1) % 5][c1];
                encrypted += matrix[(r2 + 1) % 5][c2];
            }

            else {
                encrypted += matrix[r1][c2];
                encrypted += matrix[r2][c1];
            }
        }

        System.out.println("Prepared text: " + prepared);
        System.out.println("Encrypted text: " + encrypted);

        // Decryption
        String decrypted = "";

        for (int i = 0; i < encrypted.length(); i += 2) {

            char a = encrypted.charAt(i);
            char b = encrypted.charAt(i + 1);

            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;

            for (int r = 0; r < 5; r++) {
                for (int c = 0; c < 5; c++) {

                    if (matrix[r][c] == a) {
                        r1 = r;
                        c1 = c;
                    }

                    if (matrix[r][c] == b) {
                        r2 = r;
                        c2 = c;
                    }
                }
            }

            if (r1 != r2 && c1 != c2) {
                decrypted += matrix[r1][c2];
                decrypted += matrix[r2][c1];
            }

            else if (c1 == c2) {
                decrypted += matrix[(r1 + 4) % 5][c1];
                decrypted += matrix[(r2 + 4) % 5][c2];
            }

            else {
                decrypted += matrix[r1][(c1 + 4) % 5];
                decrypted += matrix[r2][(c2 + 4) % 5];
            }
        }

        System.out.println("Decrypted text: " + decrypted);

        sc.close();
    }
}
