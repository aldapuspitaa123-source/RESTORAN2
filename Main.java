import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    static ArrayList<Menu> menuList = new ArrayList<>();
    static ArrayList<Menu> pesanan = new ArrayList<>();
    static ArrayList<Integer> jumlahPesanan = new ArrayList<>();

    public static void main(String[] args) {

        // MENU 
        menuList.add(new Menu("Nasi Goreng", 25000, "makanan"));
        menuList.add(new Menu("Ayam Bakar", 30000, "makanan"));
        menuList.add(new Menu("Sate Ayam", 28000, "makanan"));
        menuList.add(new Menu("Mie Ayam", 22000, "makanan"));

        menuList.add(new Menu("Es Teh", 8000, "minuman"));
        menuList.add(new Menu("Jus Alpukat", 15000, "minuman"));
        menuList.add(new Menu("Kopi Hitam", 10000, "minuman"));
        menuList.add(new Menu("Jus Jeruk", 12000, "minuman"));

        boolean running = true;

        while (running) {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Menu Pelanggan");
            System.out.println("2. Menu Admin");
            System.out.println("3. Keluar");
            System.out.print("Pilih: ");
            int pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1 -> menuPelanggan();
                case 2 -> menuAdmin();
                case 3 -> running = false;
                default -> System.out.println("Pilihan tidak valid!");
            }
        }
    }

    // ============================================
    // ===========   MENU PELANGGAN   =============
    // ============================================

    static void menuPelanggan() {
        pesanan.clear();
        jumlahPesanan.clear();

        System.out.println("\n=== MENU PELANGGAN ===");
        tampilkanMenu();

        while (true) {
            System.out.print("\nMasukkan nama menu (atau 'selesai'): ");
            String nama = input.nextLine();

            if (nama.equalsIgnoreCase("selesai")) break;

            Menu ditemukan = null;

            for (Menu m : menuList) {
                if (m.getNama().equalsIgnoreCase(nama)) {
                    ditemukan = m;
                    break;
                }
            }

            if (ditemukan == null) {
                System.out.println("Menu tidak ada! Coba lagi.");
            } else {
                System.out.print("Jumlah: ");
                int jml = input.nextInt();
                input.nextLine();

                pesanan.add(ditemukan);
                jumlahPesanan.add(jml);

                System.out.println("Ditambahkan!");
            }
        }

        cetakStruk();
    }

    // ============================================
    // ============   CETAK STRUK   ===============
    // ============================================

    static void cetakStruk() {
        System.out.println("\n=== STRUK PEMBAYARAN ===");

        double subtotal = 0;
        int totalMinuman = 0;
        double hargaMinumanTermurah = Double.MAX_VALUE;

        for (int i = 0; i < pesanan.size(); i++) {
            Menu m = pesanan.get(i);
            int jumlah = jumlahPesanan.get(i);
            double total = m.getHarga() * jumlah;
            subtotal += total;

            System.out.println(m.getNama() + " x" + jumlah + " = Rp " + total);

            if (m.getKategori().equalsIgnoreCase("minuman")) {
                totalMinuman += jumlah;

                if (m.getHarga() < hargaMinumanTermurah) {
                    hargaMinumanTermurah = m.getHarga();
                }
            }
        }

        double pajak = subtotal * 0.10;
        double service = 20000;
        double diskon = 0;
        double promoMinuman = 0;

        if (subtotal > 100000) {
            diskon = subtotal * 0.10;
        }

        if (subtotal > 50000 && totalMinuman >= 2) {
            promoMinuman = hargaMinumanTermurah;
        }

        double totalAkhir = subtotal + pajak + service - diskon - promoMinuman;

        System.out.println("---------------------------");
        System.out.println("Subtotal        : Rp " + subtotal);
        System.out.println("Pajak (10%)     : Rp " + pajak);
        System.out.println("Service Charge  : Rp " + service);

        if (diskon > 0) System.out.println("Diskon 10%      : -Rp " + diskon);
        if (promoMinuman > 0) System.out.println("Promo B1G1      : -Rp " + promoMinuman);

        System.out.println("---------------------------");
        System.out.println("TOTAL AKHIR     : Rp " + totalAkhir);
        System.out.println("===========================\n");
    }

    // ============================================
    // ===============   MENU ADMIN   =============
    // ============================================

    static void menuAdmin() {
        boolean admin = true;

        while (admin) {
            System.out.println("\n=== MENU ADMIN ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Ubah Harga");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Kembali");
            System.out.print("Pilih: ");
            int pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1 -> tambahMenu();
                case 2 -> ubahHarga();
                case 3 -> hapusMenu();
                case 4 -> admin = false;
                default -> System.out.println("Pilihan tidak valid!");
            }
        }
    }

    // ============================================
    // ===========   TAMBAH MENU   ================
    // ============================================

    static void tambahMenu() {
        String lagi;

        do {
            System.out.println("=== TAMBAH MENU BARU ===");
            System.out.print("Nama menu: ");
            String nama = input.nextLine();

            System.out.print("Harga menu: ");
            double harga = input.nextDouble();
            input.nextLine();

            System.out.print("Kategori (makanan/minuman): ");
            String kategori = input.nextLine();

            menuList.add(new Menu(nama, harga, kategori));
            System.out.println("Menu berhasil ditambahkan!");

            System.out.print("Tambah lagi? (ya/tidak): ");
            lagi = input.nextLine();

        } while (lagi.equalsIgnoreCase("ya"));
    }

    // ============================================
    // ============   UBAH HARGA   ================
    // ============================================

    static void ubahHarga() {
        tampilkanMenu();

        System.out.print("Pilih nomor menu yang ingin diubah: ");
        int no = input.nextInt() - 1;
        input.nextLine();

        if (no < 0 || no >= menuList.size()) {
            System.out.println("Nomor menu tidak valid!");
            return;
        }

        Menu m = menuList.get(no);

        System.out.print("Ubah harga menjadi: ");
        double hargaBaru = input.nextDouble();
        input.nextLine();

        System.out.print("Yakin ubah harga? (ya/tidak): ");
        String konf = input.nextLine();

        if (konf.equalsIgnoreCase("ya")) {
            m.setHarga(hargaBaru);
            System.out.println("Harga berhasil diubah!");
        } else {
            System.out.println("Batal diubah.");
        }
    }

    // ============================================
    // ============   HAPUS MENU   ================
    // ============================================

    static void hapusMenu() {
        tampilkanMenu();

        System.out.print("Pilih nomor menu yang ingin dihapus: ");
        int no = input.nextInt() - 1;
        input.nextLine();

        if (no < 0 || no >= menuList.size()) {
            System.out.println("Nomor menu tidak valid!");
            return;
        }

        System.out.print("Yakin hapus menu? (ya/tidak): ");
        String konf = input.nextLine();

        if (konf.equalsIgnoreCase("ya")) {
            menuList.remove(no);
            System.out.println("Menu berhasil dihapus!");
        } else {
            System.out.println("Batal dihapus.");
        }
    }

    // ============================================
    // ==========   TAMPILKAN MENU   ==============
    // ============================================

    static void tampilkanMenu() {
        System.out.println("\n=== DAFTAR MENU ===");

        System.out.println("\n--- MAKANAN ---");
        for (int i = 0; i < menuList.size(); i++) {
            if (menuList.get(i).getKategori().equals("makanan")) {
                System.out.println((i + 1) + ". " + menuList.get(i).getNama() + " - Rp " + menuList.get(i).getHarga());
            }
        }

        System.out.println("\n--- MINUMAN ---");
        for (int i = 0; i < menuList.size(); i++) {
            if (menuList.get(i).getKategori().equals("minuman")) {
                System.out.println((i + 1) + ". " + menuList.get(i).getNama() + " - Rp " + menuList.get(i).getHarga());
            }
        }
    }
}



