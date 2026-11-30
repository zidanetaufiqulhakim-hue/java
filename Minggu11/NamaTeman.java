import java.util.ArrayList;

public class NamaTeman{
    public static void main(String[] args){
        ArrayList<String> names = new ArrayList<String>();

        names.add("Emily");
        names.add("Bob");
        names.add("Cindy");

        System.out.println(names.size());
        /*
        System.out.println(names.get(0));
        System.out.println(names.get(1));
        System.out.println(names.get(2));
         */

        //Before
        System.out.println("BEFORE:");
        for (int i = 0; i < names.size(); i ++){
            System.out.println("Indeks ke-" + i + " = " + names.get(i));
        }

        //Cindy Ganti Nama
        names.set(2, "Caroline");
        System.out.println(names.get(2)); 

        //Tambah temen tapi pnegen setelah bob
        names.add(1, "Anna");

        //AFTER 1
        System.out.println("AFTER 1:");
        for (int i = 0; i < names.size(); i ++){
            System.out.println("Indeks ke-" + i + " = " + names.get(i));
        }

        // Hilangkan indeks
        names.remove(1);

        //AFTER 2
        System.out.println("AFTER 2:");
        for (int i = 0; i < names.size(); i ++){
            System.out.println("Indeks ke-" + i + " = " + names.get(i));
        }

        //mencari teman
        int posisi = names.indexOf("Emily");
        if(posisi != -1){
            System.out.println("Emily ada di posisi " + posisi);
        }
        else{
            System.out.println("Emily not found");
        }

        // mencari budi
        boolean ada = names.contains("Budi");
        System.out.println(ada);

        if(names.contains("Budi")){
            System.out.println("Budi ada");
        }
        else{
            System.out.println("BUDI TIDAK ADA");
        }

        // Hapus semua teman
        names.clear();
        if(names.size() > 0){
            for (int i = 0; i < names.size(); i ++){
                System.out.println("Indeks ke-" + i + " = " + names.get(i));
            }
        }
        else{
            System.out.println("Array Kosong, hihu!");
        }
    }
}
