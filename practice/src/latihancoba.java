import java.util.Scanner;

public class latihancoba {
    public static void main(String[] args) throws Exception {
        String nama = "Zakia";
        int sks = 80;
        double ipk = 4.0;
        boolean isLulus = true;

        System.out.println("Nama: " + nama);
        System.out.println("SKS: " + sks + " dengan IPK: " + ipk);
        System.out.println("Apakah saya lulus: " + isLulus);  
        
        int a = 20, b = 10;
        int c = 10, d = 3;
        System.out.println("hasil perkalian a dan b: " + (a*b));  
        System.out.println("hasil pembagian a dan b: " + (a/b));  
        System.out.println("hasil penjumlahan a dan b: " + (a+b));  
        System.out.println("hasil penjumlahan a dan b: " + (a+b));  
        System.out.println("hasil pembagian c dan d: " + ((double)c/d));  
        System.out.println("modulus: " + (c%d));  

        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan tanda lahir: ");
        int tanggallahir = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan nama lengkap: ");
        String namalengkap = input.nextLine();

        System.out.println("nama " + namalengkap + " lahir tanggal " +  tanggallahir);
        input.close();




    }
}
