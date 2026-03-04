package nomor3;

// Class Mahasiswa
public class Mahasiswa {

    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // Constructor
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Getter
    public String getNim() {
        return nim;
    }

    public double getIpk() {
        return ipk;
    }

    // Setter
    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    // Update IPK
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
    }

    // Cek Kelulusan
    public String cekKelulusan() {
        if (ipk >= 3.00) {
            return "Lulus";
        } else {
            return "Belum Lulus";
        }
    }

    // 🔥 Method baru Soal 3
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    // Tampilkan semua data
    public void tampilkanInfo() {

    System.out.println("====================================");
    System.out.println("      DATA AKADEMIK MAHASISWA       ");
    System.out.println("====================================");

    System.out.printf("%-10s : %s\n", "Nama", this.nama);
    System.out.printf("%-10s : %s\n", "NIM", this.nim);
    System.out.printf("%-10s : %s\n", "Jurusan", this.jurusan);
    System.out.printf("%-10s : %.2f\n", "IPK", this.ipk);
    System.out.printf("%-10s : %s\n", "Status", this.cekKelulusan());
    System.out.printf("%-10s : %s\n", "Predikat", this.hitungPredikat());

    System.out.println("====================================");
    }   
}
