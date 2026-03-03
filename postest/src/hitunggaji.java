import java.util.Scanner;

public class hitunggaji {
    public static void main(String[] args) throws Exception {        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Nama Karyawan: ");
        String namakaryawan = input.nextLine();

        System.out.print("Gaji Pokok: ");
        double gaji = input.nextDouble();

        System.out.print("Jumlah Jam Lembur: ");
        int jumlah = input.nextInt();
  
        double upahLemburPerJam = gaji / 173;

        double totalLembur = jumlah * upahLemburPerJam;

        double gajiBruto = gaji + totalLembur;

        double pajak = 0.05 * gajiBruto;

        double bpjs = 0.01 * gaji;

        double gajiBersih = gajiBruto - pajak - bpjs;

        System.out.println("=== SISTEM PAYROLL PERUSAHAAN ===");
        System.out.println("Nama Karyawan\t: " + namakaryawan);
        System.out.println("Gaji Pokok\t: " + gaji);
        System.out.println("Jumlah Jam Lembur\t: " + jumlah);
       
        System.out.println("=== SLIP GAJI ===");
        System.out.println("Karyawan\t: " + namakaryawan);
        System.out.println("Upah Lembur/jam\t: " + upahLemburPerJam);
        System.out.println("Total Uang Lembur\t: " + totalLembur);
        System.out.println("Gaji Bruto\t: " + gajiBruto);

        System.out.println("===============================");
        System.out.println("Potongan Pajak\t: " + pajak);
        System.out.println("Potongan BPJS\t: " + bpjs);
        System.out.println("===============================");
        System.out.println("Gaji Bersih\t: " + gajiBersih);


        input.close();

    }
}
