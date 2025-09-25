public class Main {
    public static void main(String[] args) {
        BangunRuang kubus = new Kubus(5);
        BangunRuang balok = new Balok(4, 3, 2);
        System.out.println("==========================");
        System.out.println("Nama : Dzulfikar fathin");
        System.out.println("NPM  : 2410631170135");
        System.out.println("==========================");

        System.out.println("======= KUBUS =======");
        System.out.println("Volume: " + kubus.hitungVolume());
        System.out.println("Luas Permukaan: " + kubus.hitungLuasPermukaan());

        System.out.println("\n======= BALOK =======");
        System.out.println("Volume: " + balok.hitungVolume());
        System.out.println("Luas Permukaan: " + balok.hitungLuasPermukaan());
    }
}
