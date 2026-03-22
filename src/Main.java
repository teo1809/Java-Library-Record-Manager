import java.io.File;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try{
            File obj=new File("librarycard.txt");
            Scanner scanner=new Scanner(obj);

            int nrc=scanner.nextInt();
            scanner.nextLine();
            System.out.println("Nr de fise este: "+nrc);

            LibraryCard[] cards=new LibraryCard[nrc];
            for(int i=0;i<nrc;i++){
                String n=scanner.nextLine();
                String a=scanner.nextLine();
                String p=scanner.nextLine();
                int c=scanner.nextInt();
                scanner.nextLine();

                cards[i]=new LibraryCard(n,a,p,c);
            }
            Arrays.sort(cards);
            for(LibraryCard l:cards){
                System.out.println(l);
            }

        } catch (Exception e) {
            System.out.println("File not found.");
            e.printStackTrace();
        }
    }
}