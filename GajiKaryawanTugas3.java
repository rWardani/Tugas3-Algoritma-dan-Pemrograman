import java.util.Scanner;

public class GajiKaryawanTugas3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ARRAY GAJI: index 0 = A, 1 = B, 2 = C
        double[] gajiArray = {5000000, 6500000, 9500000};

        // ARRAY LEMBUR (dalam bentuk persen desimal)
        // index 0 = 30%, 1 = 32%, 2 = 34%, 3 = 36%, 4 = 38%
        double[] lemburArray = {0.30, 0.32, 0.34, 0.36, 0.38};

        String golongan;
        int jamLembur;
        double gajiPokok = 0;
        double gajiLembur = 0;
        double totalGaji = 0;
        int indexGolongan = -1;  // untuk ambil gaji dari array
        int indexLembur = -1;    // untuk ambil persen lembur dari array

        // Input Data
        System.out.print("Memasukkan Golongan Karyawan (A/B/C) : ");
        golongan = input.next().toUpperCase();

        System.out.print("Memasukkan Jumlah Jam Lembur : ");
        jamLembur = input.nextInt();

        // Menentukan index golongan dan gaji pokok berdasarkan golongan (pakai array)
        switch (golongan) {
            case "A":
                indexGolongan = 0;               // posisi A di array gaji
                break;
            case "B":
                indexGolongan = 1;               // posisi B di array gaji
                break;
            case "C":
                indexGolongan = 2;               // posisi C di array gaji
                break;
            default:
                System.out.println("Golongan Tidak Valid!");
                input.close();
                return;
        }

        // Ambil gaji pokok dari array sesuai golongan
        gajiPokok = gajiArray[indexGolongan];

        // Menentukan index lembur berdasarkan jam lembur
        if (jamLembur == 1) {
            indexLembur = 0;          // 30%
        } else if (jamLembur == 2) {
            indexLembur = 1;          // 32%
        } else if (jamLembur == 3) {
            indexLembur = 2;          // 34%
        } else if (jamLembur == 4) {
            indexLembur = 3;          // 36%
        } else if (jamLembur >= 5) {
            indexLembur = 4;          // 38%
        } else {
            indexLembur = -1;         // tidak lembur / jam lembur <= 0
        }

        // Menghitung Gaji Lembur Karyawan Berdasarkan Jam (pakai array lembur)
        if (indexLembur != -1) {
            gajiLembur = gajiPokok * lemburArray[indexLembur];
        } else {
            gajiLembur = 0;
        }

        // Menghitung Total Gaji
        totalGaji = gajiPokok + gajiLembur;

        // Output Data
        System.out.println("----------------------------------");
        System.out.println("Golongan Karyawan   : " + golongan);
        System.out.println("Gaji Pokok          : Rp " + gajiPokok);
        System.out.println("Gaji Lembur         : Rp " + gajiLembur);
        System.out.println("----------------------------------");
        System.out.println("Total Gaji          : Rp " + totalGaji);

        input.close();
    }
}
