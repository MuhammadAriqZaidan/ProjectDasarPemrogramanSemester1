package Pertemuan14;

import java.util.Scanner;

public class HitungBalok19 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, L, vol, LuasPermukaan;

        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah " + L);

        vol = hitungVolume(p, l, t);
        System.out.println("Volume Balok adalah " + vol);

        LuasPermukaan = hitungLuasPermukaanBalok(p, l, t);
        System.out.println("Luas permukaan Balok adalah " + LuasPermukaan);
        input.close();
    }

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public class LacakFungsi {
        static int kali2(int x) {
            return x * 2;
        }

        static int tambah(int a, int b) {
            return a + b;
        }

        static void cetak(int n) {
            for (int i = n; i > 0; i -= 2) {
                System.out.print(i + " ");
            }
            System.out.println();
        }

        public static void main(String[] args) {
            int a = kali2(3);
            int b = tambah(a, kali2(1));
            cetak(b);
            cetak(tambah(b, -a) + 1);
        }
    }
}
