import java.util.Scanner;
public class CaesorCipher {
    public static void main(String[] args) {
        char alp;
        int val;
        int key=4;
        String Cipher="";
        Scanner sc=new Scanner(System.in);
        for (alp='A';alp <='Z';alp++){
            val=alp-'A';
            System.err.println(alp+"="+val);
        }
        System.out.println("Enter the Plaintext:");
        String p=sc.nextLine();
        for (int i=0;i<p.length();i++){
            char ch =p.charAt(i);
            int P=ch-'A';
            int c=(P+ key)%26;
            char enChar=(char)(c+'A');
            Cipher=Cipher+enChar;
        }
        System.out.println("Encrypted text:"+Cipher);
        String decryptText="";
        for (int i =0;i<Cipher.length();i++){
            char ch=Cipher.charAt(i);
            int c=ch -'A';
            int d=(c-key+26)%26;
            char decrypt=(char)(d +'A');
            decryptText=decryptText+decrypt;
        }
        System.out.println("Decrypted Text:"+decryptText);
    }
}
