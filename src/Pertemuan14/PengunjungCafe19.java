package Pertemuan14;

public class PengunjungCafe19 {
    public static void main(String[] args) {
        String[] tamu = { "Ali", "Budi", "Citra" };
        daftarPengunjung(4, tamu);
    }

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja);

        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
}