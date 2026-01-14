
import java.util.Scanner;

public class latihan {
    public static void main(String[] args) {
        Scanner arin = new Scanner(System.in);

        String[] namaMahasiswa = new String[2];
        int[] nilaiMahasiswa = new int[2];

        boolean sudahInput = false;
        boolean running = true;

        while (running) {
            System.out.println("Menu Program");
            System.out.println("1. Nilai Mahasiswa");
            System.out.println("2. Tampilkan Seluruh Nilai Mahasiswa");
            System.out.println("3. Menghitung Jumlah Mahasiswa Lulus dan Tidak Lulus ");
            System.out.println("4. Keluar dari Program");
            System.out.print("Pilih Menu (1-4):");

            int pilihan = arin.nextInt();
            arin.nextLine();

            switch (pilihan) {
                case 1:
                    for (int i = 0; i <= 2; i++) {
                        System.out.println("Masukkan Nama Mahasiswa ke-" + (i + 1) + ": ");
                        namaMahasiswa[i] = arin.nextLine();
                        arin.nextLine();

                        System.out.println("Masukkan Nilai Mahasiswa ke-" + (i + 1) + ": ");
                        nilaiMahasiswa[i] = arin.nextInt();
                        arin.nextLine();

                    }

                    sudahInput = true;
                    break;

                case 2:
                    if (sudahInput) {
                        System.out.println("Daftar Nilai Mahasiswa:");
                        for (int i = 0; i <= 2; i++) {
                            System.out.println("Nama: " + namaMahasiswa[i] + ", Nilai: " + nilaiMahasiswa[i]);
                        }
                    }
                    break;

                case 3:

            }

        }
    }

}
