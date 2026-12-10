import java.util.Scanner;

public class HillCipher {

    static char upper(char ch) {
        if (ch >= 'a' && ch <= 'z')
            ch = (char) (ch - 'a' + 'A');
        return ch;
    }

    static int mod26(int n) {
        n = n % 26;
        if (n < 0)
            n += 26;
        return n;
    }

    // Multiplies each 3-letter block by the matrix (mod 26)
    static String transform(String text, int[][] M) {
        String result = "";

        for (int i = 0; i < text.length(); i += 3) {
            for (int r = 0; r < 3; r++) {
                int sum = 0;

                for (int c = 0; c < 3; c++)
                    sum += M[r][c] * (text.charAt(i + c) - 'A');

                result += (char) ('A' + mod26(sum));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 9-letter key (for 3x3 matrix): ");
        String key = sc.nextLine();

        if (key.length() != 9) {
            System.out.println("Invalid key! Key must be exactly 9 letters.");
            sc.close();
            return;
        }

        int[][] K = new int[3][3];

        for (int i = 0; i < 9; i++) {
            char ch = upper(key.charAt(i));

            if (ch < 'A' || ch > 'Z') {
                System.out.println("Invalid key! Use letters A-Z only.");
                sc.close();
                return;
            }

            K[i / 3][i % 3] = ch - 'A';
        }

        // Adjugate matrix
        int[][] adj = new int[3][3];

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                adj[c][r] = K[(r + 1) % 3][(c + 1) % 3] * K[(r + 2) % 3][(c + 2) % 3]
                          - K[(r + 1) % 3][(c + 2) % 3] * K[(r + 2) % 3][(c + 1) % 3];
            }
        }

        // Determinant
        int det = 0;

        for (int c = 0; c < 3; c++)
            det += K[0][c] * adj[c][0];

        det = mod26(det);

        // Modular inverse
        int detInv = -1;

        for (int x = 1; x < 26; x++) {
            if ((det * x) % 26 == 1) {
                detInv = x;
                break;
            }
        }

        if (detInv == -1) {
            System.out.println("Invalid key! Determinant has no inverse mod 26.");
            sc.close();
            return;
        }

        // Inverse key matrix
        int[][] Kinv = new int[3][3];

        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                Kinv[r][c] = mod26(detInv * adj[r][c]);

        System.out.print("Enter plaintext: ");
        String raw = sc.nextLine();
        String clean = "";

        for (int i = 0; i < raw.length(); i++) {
            char ch = upper(raw.charAt(i));

            if (ch >= 'A' && ch <= 'Z')
                clean += ch;
        }

        if (clean.length() == 0) {
            System.out.println("Plaintext must contain at least one letter.");
            sc.close();
            return;
        }

        while (clean.length() % 3 != 0)
            clean += 'X';

        String encrypted = transform(clean, K);
        String decrypted = transform(encrypted, Kinv);

        System.out.println("Prepared text: " + clean);
        System.out.println("Encrypted text: " + encrypted);
        System.out.println("Decrypted text: " + decrypted);

        sc.close();
    }
}