import java.util.Scanner;

public class BelanjaBarangMada {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Nama Barang1: ");
        String barang1 = input.nextLine();
        System.out.println("Harga Barang1: ");
        Double Harga1= input.nextDouble();
        System.out.println("Nama Barang2: ");
        String barang2 = input.next();
        System.out.println("Harga Barang2");
        Integer harga2 = input.nextInt();

        System.out.println("nama barang1 "+barang1);
        System.out.println("harga barang1 "+barang1);
        System.out.println("nama barang2 "+barang2);
        System.out.println("harga barang2 "+barang2);
        
    }
}
