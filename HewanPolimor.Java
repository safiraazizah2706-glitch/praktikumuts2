public class HewanPolimor {
    public static void main(String[] args) {

        Hewan h = new Hewan();
        Herbivora herbivora = new Herbivora();
        Karnivora karnivora = new Karnivora();
        Kelinci kelinci = new Kelinci();

        h.suara();
        herbivora.suara();
        karnivora.suara();
        kelinci.suara();
    }
}