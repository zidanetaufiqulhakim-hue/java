import java.util.Scanner;
import java.util.ArrayList;

public class TodoList {
    public static void main(String[] args){
        boolean isMainRunning = true;
        ArrayList<String> todos = new ArrayList<String>();


        while (isMainRunning) {
            // Meanmpilkan Menu Fitur
            System.out.println("1: Tambah To do List");
            System.out.println("2: Ubah To do List");
            System.out.println("3: Hapus To do List");
            System.out.println("4: Tampilkan To do List");
            System.out.println("5: Keluar");

            //Meminta User Input
            Scanner in = new Scanner(System.in); 
            System.out.print("\nMasukan Opsi Fitur: ");
            String userOption = in.nextLine();
            
            switch (userOption) {
                case "1": // menambah to do list dalam array (.add)
                    //Meminta user to do list yang diatambahkan
                    Scanner inCase1 = new Scanner(System.in);
                    System.out.print("Tambah to-do: ");
                    String newTodo = inCase1.nextLine();

                    // Cek dulu apakah to-do sudah ada
                    if (todos.contains(newTodo)){
                        System.out.println("To do Sudah ada, silahkan ulangi\n");
                    }
                    else{
                        //Menambah to do baru dalam array todos
                        todos.add(newTodo);
                        System.out.println("Sudah ditambahkan");
                    }
                    break;

                case "2":// Mengubah to do list dalam array (.add)
                    //Meminta user to do list yang ingin diubah
                    Scanner inCase2 = new Scanner(System.in);
                    System.out.print("Ganti to-do: ");
                    String selectedTodo = inCase2.nextLine();

                    //Meminta user to do list yang ingin diubah menjadi to do yang diingin kan
                    System.out.print(" Menjadi: - > ");
                    String toBe = inCase2.nextLine();

                    //Menggati to do yang dipilih
                    todos.set(todos.indexOf(selectedTodo), toBe);

                    // Feedback ke User
                    System.out.println("Berhasil mengubah " + selectedTodo + "->" + toBe);
                    break;

                case "3":
                    //Meminta user menghapus to-do yang diinginkan
                    Scanner inCase3 = new Scanner(System.in);
                    System.out.print("Hapus to-do: ");
                    String deletedTodo = inCase3.nextLine();

                    //menghapus to do dalam array yang diinginkan
                    todos.remove(deletedTodo);

                    //Feedback ke USer
                    System.out.println("Berhasil Menghapus: " + deletedTodo);
                    break;

                case "4":
                    // Menapilkan to-does
                    System.out.println("To-do List:");
                    for(int i = 0; i < todos.size(); i++){
                        System.out.println("[] " + todos.get(i));
                    }
                    break;

                case "5":
                    isMainRunning = false;
                    break;

                default:
                    System.out.println("Pilihan di luar Opsi");
                    break;
            }
        }
        System.out.println("Aplikasi selesai");
    }
    
}
