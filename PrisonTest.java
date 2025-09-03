public class PrisonTest {
    public static void main(String[] args) {
        System.out.println("=== Praktikum Memulai Objek ===");
        System.out.println("Membuat dua objek Prisoner...\n");

        // Membuat dua objek Prisoner
        Prisoner bubba = new Prisoner();
        Prisoner twitch = new Prisoner();

        // Mengisi properti bubba
        bubba.name = "Bubba";
        bubba.height = 2.08; // dalam meter
        bubba.sentence = 4;

        // Mengisi properti twitch
        twitch.name = "Twitch";
        twitch.height = 1.73;
        twitch.sentence = 3;

        // Menampilkan informasi prisoner
        System.out.println("Prisoner 1:");
        System.out.println("Nama: " + bubba.name);
        System.out.println("Tinggi: " + bubba.height + " m");
        System.out.println("Masa Hukuman: " + bubba.sentence + " tahun");
        bubba.think();

        System.out.println("\nPrisoner 2:");
        System.out.println("Nama: " + twitch.name);
        System.out.println("Tinggi: " + twitch.height + " m");
        System.out.println("Masa Hukuman: " + twitch.sentence + " tahun");
        twitch.think();

        // Uji apakah bubba == twitch (false)
        System.out.println("\nTes 1 - Membandingkan objek dengan == :");
        System.out.println("bubba == twitch: " + (bubba == twitch)); // false
        System.out.println("Alamat memori bubba: " + bubba);
        System.out.println("Alamat memori twitch: " + twitch);

        // Ubah properti twitch agar sama dengan bubba
        System.out.println("\nMengubah properti twitch agar sama dengan bubba...");
        twitch.name = "Bubba";
        twitch.height = 2.08;
        twitch.sentence = 4;

        // Uji lagi apakah bubba == twitch (masih false)
        System.out.println("\nTes 2 - Membandingkan objek setelah properti disamakan:");
        System.out.println("bubba == twitch: " + (bubba == twitch)); // false

        // Eksperimen dengan referensi objek
        System.out.println("\nTes 3 - Mengubah referensi objek:");
        Prisoner bubbaCopy = bubba;
        System.out.println("bubba == bubbaCopy: " + (bubba == bubbaCopy)); // true

        // Eksperimen dengan String
        System.out.println("\nTes 4 - Membandingkan String:");
        String s1 = new String("Test");
        String s2 = new String("Test");
        System.out.println("s1 == s2 (dengan new): " + (s1 == s2)); // false

        String s3 = "Test";
        String s4 = "Test";
        System.out.println("s3 == s4 (tanpa new): " + (s3 == s4)); // true

        System.out.println("\n=== Praktikum Selesai ===");
    }
}