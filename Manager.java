public class Manager extends Pekerja {

    private String departemen;

    public Manager(String departemen, double gaji,
                   int tahun, int bulan, int hari,
                   int jumlahAnak, String nama, String nik,
                   boolean jenisKelamin, boolean menikah) {

        super(gaji, tahun, bulan, hari, jumlahAnak,
              nama, nik, jenisKelamin, menikah);
        this.departemen = departemen;
    }

    public double getPendapatan() {
        return super.getPendapatan() + (gaji * 0.10);
    }

    public String toString() {
        return super.toString() +
               "\ndepartemen : " + departemen;
    }
}