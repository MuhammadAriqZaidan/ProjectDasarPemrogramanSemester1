package Pertemuan15;


import java.util.Scanner;

public class EvaluasiKecepatanInternet19 {
    public static void main(String[] args) {
        double[] hasil = new double[5];
        int gagal = 0;
        double rataAkhir;
        String status;

        Scanner input = new Scanner(System.in);

        for (int i = 0; i < hasil.length; i++) {
            System.out.print("Input hasil kecepatan ke-" + (i + 1) + ": ");
            hasil[i] = input.nextDouble();
            if (hasil[i] == 0) {
                gagal++;
            }
        }

        rataAkhir = hitungRata(hasil, gagal);
        status = tentukanStatus(rataAkhir);

        System.out.println("-------------------------------------------------");
        System.out.println("Rata-rata kecepatan internet adalah: " + rataAkhir);
        System.out.println("Status internet anda adalah: " + status);
    }

    public static double hitungRata(double hasil[], int gagal) {
        int berhasil;
        double total = 0.0, rata;

        if (gagal == 5) {
            rata = 0.0;
            return rata;
        } else {
            for (int i = 0; i < hasil.length; i++) {
                total += hasil[i];
            }
            berhasil = hasil.length - gagal;
            rata = total / berhasil;
            return rata;
        }

    }

    public static String tentukanStatus(double rataAkhir) {
        String status;
        if (rataAkhir >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }
        return status;
    }
}