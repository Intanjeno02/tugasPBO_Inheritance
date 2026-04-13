package Universitas;

public class SivitasAkademika {
    private String nama;
    private int umur;

    public SivitasAkademika(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public void tampilkanInfo() {
        System.out.println("Nama sivitas akademika: " + nama);
        System.out.println("Umur sivitas akademika: " + umur);
    }
}
