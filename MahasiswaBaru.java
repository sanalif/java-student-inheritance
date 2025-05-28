public class MahasiswaBaru extends Mahasiswa {
    @Override
    public void isiBiodata(String nama, int nilai) {
        this.nama = nama;
        this.nilai = nilai;
        System.out.println("nama: " + nama + ", nilai: " + nilai);
    }

    public static void main(String[] args) {
        MahasiswaBaru yun = new MahasiswaBaru();
        yun.isiBiodata("ahmad", 80);
        yun.registrasi();
        yun.testMasuk();
    }
}
