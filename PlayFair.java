import java.util.Scanner;
public class PlayFair {
    public static void main(String[] args) {
        char mat[][]=new char[5][5];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the keyword:");
        String key=sc.nextLine().toUpperCase();
        for (int i=0;i<key.length();i++){
            mat[i/5][i%5]=key.charAt(i);
        }
        int count=key.length();
        for(char ch='A';ch<='Z';ch++){
            if(ch=='J'){
                continue;
            }
            boolean found=false;
            for (int i=0;i<5;i++){
                for(int j=0;j<5;j++){
                    if(mat[i][j]==ch){
                        found=true;
                    }
                }
            }
            if (found==false && count<25){
                mat[count/5][count%5]=ch;
                count++;
            }
        }
        System.out.println("Enter the Plaintext:");
        String text=sc.nextLine().toUpperCase();


        String preparedText="";
        for (int i =0;i<text.length();){
            char first=text.charAt(i);
            if(i+1 < text.length()){
                char second = text.charAt( i+1);
                if(first == second){
                    preparedText=preparedText+first +'X';
                    i++;
                }else{
                    preparedText=preparedText+first+second;
                    i+=2;
                }
            }else{
                preparedText=preparedText+first+'X';
                i++;
            }
        }
        System.out.println("Prepared Text:"+preparedText);
        for (int i =0;i<preparedText.length();i+=2){
            char first=preparedText.charAt(i);
            char second=preparedText.charAt(i+1);

            System.out.println(first+""+second);
            int row1=-1,col1=-1;
            int row2=-1,col2=-1;

            for (int r = 0; r < 5; r++) {
                for (int c = 0; c < 5; c++) {

                    if (mat[r][c] == first) {
                        row1 = r;
                        col1 = c;
                    }

                    if (mat[r][c] == second) {
                        row2 = r;
                        col2 = c;
                    }
                }
            }
        }
    }
}
