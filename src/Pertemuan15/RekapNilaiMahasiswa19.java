package Pertemuan15;

import java.util.Scanner;

public class RekapNilaiMahasiswa19 {

    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double na = 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
        return na;
    }

    static String tentukanStatus(double na) {
        String status;
        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        char jawab;

        do {
            System.out.print("\nNama mahasiswa: ");
            String nama = input.nextLine();

            double kuis, uts, uas, tugas;

            do {
                System.out.print("Nilai Kuis: ");
                kuis = input.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Nilai UTS: ");
                uts = input.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Nilai UAS: ");
                uas = input.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uas < 0 || uas > 100);

            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                do {
                    System.out.print("Nilai Tugas " + (i+1) + ": ");
                    tugas = input.nextDouble();
                    if (tugas < 0 || tugas > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (tugas < 0 || tugas > 100);
                totalTugas += tugas;
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);
            System.out.printf("%s | NA: %.2f | %s%n", nama, na, status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            jawab = input.next().charAt(0);
            input.nextLine();
        } while (jawab == 'y' || jawab == 'Y');

        System.out.println("\nJumlah mahasiswa  : " + jumlahMhs);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
    }
}