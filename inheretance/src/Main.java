import Universitas.*;

public class Main {
    public static void main(String[] args) {
        Dosen dosen1 = new Dosen("Pak Zulfikri", 65, "10533244");
        Dosen dosen2 = new Dosen("Bu Sulastri", 60, "10258887");
        Mahasiswa mahasiswa1 = new Mahasiswa("Intan", 19, "105224009", 3.9);
        Mahasiswa mahasiswa2 = new Mahasiswa("Zergan", 20, "105224010", 3.6);
        AsistenPraktikum asprak1 = new AsistenPraktikum("Tata", 20, "1052340060", 4.0, "Pemrograman Berorientasi Objek", 2500000);
        AsistenPraktikum asprak2 = new AsistenPraktikum("Rendi", 21, "1052340061", 3.9, "Jaringan Komputer", 2500000);

        System.out.println("================================");
        System.out.println("          Data Dosen            ");
        System.out.println("================================");
        dosen1.tampilkanInfo();
        dosen2.tampilkanInfo();

        System.out.println("================================");
        System.out.println("        Data Mahasiswa          ");
        System.out.println("================================");
        mahasiswa1.tampilkanInfo();
        mahasiswa2.tampilkanInfo();

        System.out.println("================================");
        System.out.println("     Data Asisten Praktikum     ");
        System.out.println("================================");
        asprak1.tampilkanInfo();
        asprak2.tampilkanInfo();

    }
}
