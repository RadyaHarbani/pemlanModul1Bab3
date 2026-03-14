package TugasPraktikum3OverloadingConstructor;

public class LingkaranMain {
    public static void main(String[] args) {

        System.out.println("\n-------------------------------------");
        System.out.println("Nama  : Radya Hukma Shabiyyaa Harbani");
        System.out.println("NIM   : 255150707111004");
        System.out.println("Kelas : Teknologi Informasi - A");
        System.out.println("-------------------------------------");

        Lingkaran l = new Lingkaran(3);
        l.setTinggi(10);
        l.displayMessage();

        Lingkaran l2 = new Lingkaran(4, 10);
        l2.displayMessage();

        Lingkaran Lstring = new Lingkaran("6", "12");
        Lstring.displayMessage();
    }
}