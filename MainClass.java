public class MainClass {
    public static void main(String[] args) {
        MahasiswaBaru mhsBaru = new MahasiswaBaru();
        mhsBaru.isiBiodata("ahmad", 80);
        mhsBaru.registrasi();
        mhsBaru.testMasuk();

        System.out.println();

        MahasiswaTransfer mhsTransfer = new MahasiswaTransfer();
        mhsTransfer.isiBiodata("budi", 90);
        mhsTransfer.registrasi();
        mhsTransfer.testMasuk();
        mhsTransfer.infoTambahan();
    }
}
