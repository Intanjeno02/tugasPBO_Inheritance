package Universitas;

public class Dosen extends SivitasAkademika {
    private String NIDN;

    public Dosen(String nama, int umur, String NIDN) {
        super(nama, umur);
        this.NIDN = NIDN;
    }

    public String getNIDN() {
        return NIDN;
    }

    public void setNIDN(String NIDN) {
        this.NIDN = NIDN;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("NIDN dosen: " + NIDN);
    }
}
