package nomor2;

// Class Mahasiswa
public class Mahasiswa {

    // Atribut dibuat private (Enkapsulasi)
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

    // Getter untuk NIM (untuk pencarian)
    public String getNim() {
        return nim;
    }

    // Getter IPK
    public double getIpk() {
        return ipk;
    }

    // Setter IPK
    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    // Method update IPK
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
    }

    // Method cek kelulusan
    public String cekKelulusan() {
        if (ipk >= 3.00) {
            return "Lulus";
        } else {
            return "Belum Lulus";
        }
    }

    // Method tampilkan informasi
    // public void tampilkanInfo() {
    //     System.out.println("Nama    : " + nama);
    //     System.out.println("NIM     : " + nim);
    //     System.out.println("Jurusan : " + jurusan);
    //     System.out.println("IPK     : " + ipk);
    //     System.out.println("Status  : " + cekKelulusan());
    // }

    public void tampilkanInfo() {

    System.out.println("====================================");
    System.out.println("      DATA AKADEMIK MAHASISWA       ");
    System.out.println("====================================");

    System.out.printf("%-10s : %s\n", "Nama", this.nama);
    System.out.printf("%-10s : %s\n", "NIM", this.nim);
    System.out.printf("%-10s : %s\n", "Jurusan", this.jurusan);
    System.out.printf("%-10s : %.2f\n", "IPK", this.ipk);
    System.out.printf("%-10s : %s\n", "Status", this.cekKelulusan());

    System.out.println("====================================");
}
}