package tugas;

import java.util.ArrayList;

public class KelasKuliah {

    private ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<Mahasiswa>();

    public void tambahMahasiswa(Mahasiswa m) {
        daftarMahasiswa.add(m);
    }

    public void tampilkanSemua() {

        System.out.println("===== DATA MAHASISWA =====");

        for (int i = 0; i < daftarMahasiswa.size(); i++) {

            Mahasiswa m = daftarMahasiswa.get(i);

            System.out.println((i + 1) + ". "
                    + m.getNama()
                    + " | "
                    + m.getNpm()
                    + " | Nilai : "
                    + m.getNilai());

        }

    }

    public double hitungRataRata() {

        double total = 0;

        for (Mahasiswa m : daftarMahasiswa) {
            total += m.getNilai();
        }

        return total / daftarMahasiswa.size();

    }

    public int jumlahLulus() {

        int jumlah = 0;

        for (Mahasiswa m : daftarMahasiswa) {

            if (m.lulus()) {
                jumlah++;
            }

        }

        return jumlah;

    }

    public int jumlahMahasiswa() {
        return daftarMahasiswa.size();
    }

}