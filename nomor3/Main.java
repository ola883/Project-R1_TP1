package nomor3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Membuat 5 objek mahasiswa
        Mahasiswa[] daftar = {
            new Mahasiswa("Andi Pratama", "2440001", "Teknik Informatika", 3.75),
            new Mahasiswa("Budi Santoso", "2440002", "Sistem Informasi", 3.40),
            new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90),
            new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri", 3.00),
            new Mahasiswa("Bulan Suci", "2440005", "Akuntansi", 3.20)
        };

        // Input NIM yang ingin diupdate
        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimCari = input.nextLine();

        boolean ditemukan = false;

        // Loop mencari mahasiswa berdasarkan NIM
        for (Mahasiswa mhs : daftar) {

            if (mhs.getNim().equals(nimCari)) {

                System.out.print("Masukkan IPK baru: ");
                double ipkBaru = Double.parseDouble(input.nextLine());

                mhs.updateIpk(ipkBaru);

                System.out.println("Data berhasil diperbarui!\n");

                System.out.println("=== Data Mahasiswa ===");
                mhs.tampilkanInfo();

                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Mahasiswa dengan NIM tersebut tidak ditemukan.");
        }

        input.close();
    }
}