public class MahasiswaTransfer extends MahasiswaLanjut {
    @Override
    public void isiBiodata(String nama, int nilai) {
        this.nama = nama;
        this.nilai = nilai;
        System.out.println("Mahasiswa transfer - nama: " + nama + ", nilai: " + nilai);
    }
}
