package Pertemuan14;

import java.util.Scanner;

public class BankSampah19 {

    static double[] inputSetoran(Scanner sc, int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\nData setoran:");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah " + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double hargaPerKg = 3000;

        System.out.print("Jumlah nasabah: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0");
            return;
        }

        double[] setoran = inputSetoran(sc, n);
        tampilSetoran(setoran);

        System.out.println("\nTotal setoran: " + totalSetoran(setoran) + " kg");

        System.out.println("\nSaldo nasabah:");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah %d: Rp%.0f%n", i + 1, hitungSaldo(setoran[i], hargaPerKg));
        }

        int idx = nasabahTerbanyak(setoran);
        System.out.println("\nSetoran terbanyak: Nasabah " + (idx + 1) + " (" + setoran[idx] + " kg)");
        sc.close();
    }
}
