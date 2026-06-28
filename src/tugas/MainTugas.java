package tugas;

// Nama : Ahmad Zaini
// NPM  : 2410010127

public class MainTugas {

    public static void main(String[] args) {

        KelasKuliah kelas = new KelasKuliah();

        kelas.tambahMahasiswa(new Mahasiswa("Ahmad", "231001001", 85));
        kelas.tambahMahasiswa(new Mahasiswa("Budi", "231001002", 70));
        kelas.tambahMahasiswa(new Mahasiswa("Citra", "231001003", 55));
        kelas.tambahMahasiswa(new Mahasiswa("Doni", "231001004", 90));
        kelas.tambahMahasiswa(new Mahasiswa("Eka", "231001005", 65));

        String[] matkul = {
            "Pemrograman Berbasis Objek",
            "Basis Data",
            "Pemrograman Web"
        };

        System.out.println("===== DAFTAR MATA KULIAH =====");

        for (String mk : matkul) {
            System.out.println("- " + mk);
        }

        System.out.println();

        kelas.tampilkanSemua();

        System.out.println();

        System.out.println("Rata-rata Nilai : " + kelas.hitungRataRata());

        System.out.println("Jumlah Mahasiswa Lulus : " + kelas.jumlahLulus());

        System.out.println();

        kelas.tambahMahasiswa(new Mahasiswa("Fajar", "231001006", 80));

        System.out.println("Jumlah Mahasiswa Setelah Ditambah : "
                + kelas.jumlahMahasiswa());

        System.out.println();

        kelas.tampilkanSemua();

    }

}