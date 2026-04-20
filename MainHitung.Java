public class MainHitung {
    public static void main(String[] args) {

        Hitung h = new Hitung();

        System.out.println("Pertambahan 2 angka (int): " + h.tambah(3, 5));
        System.out.println("Pertambahan 2 angka (double): " + h.tambah(5.5, 3.3));
        System.out.println("Pertambahan 3 angka (int): " + h.tambah(1, 2, 3));
    }
}