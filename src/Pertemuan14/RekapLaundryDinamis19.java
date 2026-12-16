package Pertemuan14;

import java.util.Scanner;

public class RekapLaundryDinamis19 {

    static void inputData(Scanner sc, int[][] data, String[] layanan) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + "Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] layanan, int[] harga) {
        System.out.printf("%n%-15s%-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%12s", "Hari ke-" + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s%-10d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%12d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("\nLayanan tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int totalPerHari(int[][] data, int idxHari) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i][idxHari];
        }
        return total;
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        for (int j = 1; j < data[0].length; j++) {
            if (totalPerHari(data, j) > totalPerHari(data, idxMax)) {
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalSemua = 0;
        System.out.println("\nPendapatan per layanan:");
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            totalSemua += pendapatan;
            System.out.println("- " + layanan[i] + ": Rp" + pendapatan);
        }
        System.out.println("Total pendapatan: Rp" + totalSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Jumlah hari: ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan hari harus lebih dari 0");
            return;
        }

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg: ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }

        inputData(sc, data, layanan);
        tampilData(data, layanan, harga);
        tampilLayananTertinggi(data, layanan);

        int hari = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (hari + 1) + " (" + totalPerHari(data, hari) + " kg)");

        tampilPendapatan(data, layanan, harga);
        sc.close();
    }
}
