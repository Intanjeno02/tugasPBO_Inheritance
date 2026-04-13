package Universitas;

public class Mahasiswa extends SivitasAkademika {
    private String NIM;
    private double IPK;

    public Mahasiswa(String nama, int umur, String NIM, double IPK) {
        super(nama, umur);
        this.NIM = NIM;
        this.IPK = IPK;
    }

    public String getNIM() {
        return NIM;
    }

    public void setNIM(String NIM) {
        this.NIM = NIM;
    }

    public double getIPK() {
        return IPK;
    }

    public void setIPK(double IPK) {
        this.IPK = IPK;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("NIM mahasiswa: " + NIM);
        System.out.println("IPK mahasiswa: " + IPK);
    }
}
