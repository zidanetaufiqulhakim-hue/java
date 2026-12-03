import java.util.Scanner;

public class HitungAngkaPositif {
    public static void main(String args[]){
        int jumlah = 0;
        Scanner userIn = new Scanner(System.in);

        boolean mainIsRunning = true;
         while(mainIsRunning){
            // meminta user memasukan angka
            System.out.print("Mauskan Angka yang akan dijumlah: ");
            int inputAngka = userIn.nextInt();

            // check angka dari user: jika negatif break jika tida lanjut looping
            if(inputAngka < 0){
                break;
            }

             // Menjumlahkan semua angka yang diinput
             jumlah += inputAngka;
         }
         // Menampilakan hasil
         System.out.println("Jumlah: " + jumlah);
         userIn.close();
    }
}
