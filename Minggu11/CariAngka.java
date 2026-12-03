import java.util.Scanner;

public class CariAngka {
    //latihan 1 Jump Statement
    public static void main(String args[]){
        //Minta user input angka dulu
        Scanner in = new Scanner(System.in);
        System.out.print("Masukan Angka yang dipilih: ");
        int selectedNumber = in.nextInt();

        //loop sampai angka yang dipilih
        for(int i = 1; i<=100; i++){
            System.out.println(i);
            if (i == selectedNumber){
                break;
            }
        }
        System.out.println("\nProgram Selesai");
        in.close();

    }
}
