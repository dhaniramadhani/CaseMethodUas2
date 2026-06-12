package UasPrakt24;

public class FilmMain24 {

    public static void main(String[] args) {

        BinarySearchTreefilm24 bst = new BinarySearchTreefilm24();

        Film24[] daftarFilm = {
            new Film24("FL105", "Mencuri Raden Saleh", "Crime", 8.6),
            new Film24("FL102", "Agak Laen 2", "Comedy", 8.9),
            new Film24("FL108", "Sekawan Limo 2", "Horror Comedy", 8.8),
            new Film24("FL101", "Pengabdi Setan", "Horror", 8.5),
            new Film24("FL104", "Avengers: Endgame", "Action", 9.0),
            new Film24("FL107", "Openheimer", "Sci-Fi", 9.5)
        };

        for (Film24 film : daftarFilm) {
            bst.add(film);
        }

        System.out.println("===== DATA FILM IN ORDER =====");
        bst.traverseInOrder(bst.root);

        System.out.println("===== DATA FILM PRE ORDER =====");
        bst.traversePreOrder(bst.root);

        String[] cariFilm = {"FL104", "FL110"};

        System.out.println("===== HASIL PENCARIAN =====");

        for (String kode : cariFilm) {
            System.out.print("Pencarian " + kode + " : ");

            if (bst.find(kode)) {
                System.out.println("Ditemukan");
            } else {
                System.out.println("Tidak Ditemukan");
            }
        }

        System.out.println("\nJumlah Film : "
                + bst.hitungJumlahFilm(bst.root));

        System.out.println("\n===== FILM DENGAN RATING TERTINGGI =====");

        Film24 terbaik = bst.cariRatingTertinggi(bst.root);

        if (terbaik != null) {
            terbaik.tampilInformasi();
        }
    }
}