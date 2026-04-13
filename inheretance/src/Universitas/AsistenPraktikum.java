package Universitas;

public class AsistenPraktikum extends Mahasiswa {
    private String matkulPraktikum;
    private double honor;

    public AsistenPraktikum(String nama, int umur, String NIM, double IPK, String matkulPraktikum, double honor) {
        super(nama, umur, NIM, IPK);
        this.matkulPraktikum = matkulPraktikum;
        this.honor = honor;
    }

    public String getMatkulPraktikum() {
        return matkulPraktikum;
    }

    public void setMatkulPraktikum(String matkulPraktikum) {
        this.matkulPraktikum = matkulPraktikum;
    }

    public double getHonor() {
        return honor;
    }

    public void setHonor(double honor) {
        this.honor = honor;
    }

    @Override
    public void tampilkanInfo() { 
        super.tampilkanInfo();
        System.out.println("Mata kuliah praktikum: " + matkulPraktikum);
        System.out.println("Honor asisten praktikum: " + honor);
    }
}