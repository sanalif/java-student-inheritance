public abstract class Mahasiswa {
    protected String nama;
    protected int nilai;

    public abstract void isiBiodata(String nama, int nilai);

    public void registrasi() {
        System.out.println("nama " + nama + " telah melakukan registrasi");
    }

    public void testMasuk() {
        System.out.println("nilai test anda " + nilai);
    }
}
