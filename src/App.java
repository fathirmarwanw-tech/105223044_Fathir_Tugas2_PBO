import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("\nMasukkan jumlah mahasiswa: ");
        int jumlah = input.nextInt();

        // 1. Deklarasi Array
         int[] nilaiMahasiswa = new int[jumlah];

        // 2. Perulangan untuk Input Nilai
        for (int i = 0; i < jumlah; i++) {
        System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
        int tempNilai = input.nextInt();

            // 3. Perbandingan (Validation)
            if (tempNilai < 0 || tempNilai > 100) {
            System.out.println("Nilai tidak valid! Masukkan antara 0-100.");
            i--;
              } else {
            nilaiMahasiswa[i] = tempNilai;
            }
        }

        // --- KERJAKAN LOGIKA DI BAWAH INI ---
        // 4. Hitung Rata-rata, Tertinggi, Terendah
        int total = 0;
        int max = nilaiMahasiswa[0];
        int min = nilaiMahasiswa[0];
        int lulus = 0;

        for (int i = 0; i < jumlah; i++) {
        total += nilaiMahasiswa[i];

        if (nilaiMahasiswa[i] > max) max = nilaiMahasiswa[i];
        if (nilaiMahasiswa[i] < min) min = nilaiMahasiswa[i];

        if (nilaiMahasiswa[i] > 75) lulus++;
        }

        double rata = (double) total / jumlah;

        // 5. Tampilkan Hasil dan Status Kelulusan
        System.out.println("\n--- HASIL ANALISIS ---");
        for (int i = 0; i < jumlah; i++) {
        if (nilaiMahasiswa[i] > 75) {
            System.out.println("Mahasiswa " + (i + 1) + ": " + nilaiMahasiswa[i] + " (Lulus)");
        } else {
            System.out.println("Mahasiswa " + (i + 1) + ": " + nilaiMahasiswa[i] + " (Tidak Lulus)");
            }
        }

        int diAtasRata = 0;
        for (int i = 0; i < jumlah; i++) {
        if (nilaiMahasiswa[i] > rata) diAtasRata++;
        }

        System.out.println("\nNilai Rata-rata: " + rata);
        System.out.println("Nilai Tertinggi: " + max);
        System.out.println("Nilai Terendah: " + min);
        System.out.println("Jumlah Mahasiswa Lulus: " + lulus);
        System.out.println("Jumlah di Atas Rata-rata: " + diAtasRata);

        input.close();
    }
}
