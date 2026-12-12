package Pertemuan15;

import java.util.Scanner;

public class RekapJamKerja19 {
    static int cariJamTerbanyak(int[] jp) {
        int max = jp[0];
        for (int j = 1; j < jp.length; j++) {
            if (jp[j] > max) {
                max = jp[j];
            }
        }
        return max;
    }

    static String tentukanStatusLembur(int total) {
        if (total > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        int jumlahPegawai;

        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah pegawai: ");
        jumlahPegawai = input.nextInt();
        input.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5];
        int[] totalHari = { 0, 0, 0, 0, 0 };
        int total, terbanyak, hariTertinggi;
        String status;

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("Masukkan nama: ");
            nama[i] = input.nextLine();

            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Masukkan jam ke-" +(j+1)+ ": ");
                    jam[i][j] = input.nextInt();
                    if (jam[i][j] < 0 || jam[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jam[i][j] < 0 || jam[i][j] > 12);
            }
            input.nextLine();
        }
        System.out.println("\n===== REKAP PER PEGAWAI =====");
        for (int i = 0; i < jumlahPegawai; i++) {
            total = 0;
            for (int j = 0; j < 5; j++) {
                total += jam[i][j];
                totalHari[j] += jam[i][j];
            }
            terbanyak = cariJamTerbanyak(jam[i]);
            status = tentukanStatusLembur(total);

            System.out.println(nama[i] + " | total: " + total + " | terbanyak: " + terbanyak + " | " + status);
        }

        System.out.println("\n===== TOTAL PER HARI =====");
        hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalHari[j]);
            if (totalHari[j] > totalHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari tertinggi: hari " + (hariTertinggi + 1));
        input.close();
    }
}