import java.util.Scanner;

public class AdSense {

    // ================= CLASS =================
    static class AkunYoutube {
        String namaUser;
        String namaChannel;
        String email;
        int saldo;
        String status;
        Video[] videos = new Video[100];
        int jumlahVideo = 0;
    }

    static class Video {
        String judul;
        int durasi;
        int jumlahTayang;
        String tanggalPublish;

        Video(String j, int d, int t, String tp) {
            judul = j;
            durasi = d;
            jumlahTayang = t;
            tanggalPublish = tp;
        }
    }

    static AkunYoutube[] akun = new AkunYoutube[100];
    static int jumlahAkun = 0;

    // ================= UI HELPER =================
    static void header(String title) {
        System.out.println("\n========================================");
        System.out.println(" " + title);
        System.out.println("========================================");
    }

    static void line() {
        System.out.println("----------------------------------------");
    }
    // ================= UI HELPER =================

    // ================= VALIDATOR =================
    static int inputInt(Scanner input, String pesan) {
        while (true) {
            System.out.print(pesan);
            if (input.hasNextInt()) {
                int val = input.nextInt();
                input.nextLine();
                return val;
            } else {
                System.out.println("Input harus angka!");
                input.nextLine();
            }
        }
    }

    static String inputString(Scanner input, String pesan) {
        String teks;
        do {
            System.out.print(pesan);
            teks = input.nextLine();
            if (teks.isEmpty()) {
                System.out.println("Input tidak boleh kosong!");
            }
        } while (teks.isEmpty());
        return teks;
    }

    static String inputEmail(Scanner input) {
        while (true) {
            System.out.print("Email: ");
            String email = input.nextLine();
            if (email.contains("@")) {
                return email;
            }
            System.out.println("Email harus mengandung '@'!");
        }
    }
	
	static AkunYoutube cariChannel(String channel) {
        for (int i = 0; i < jumlahAkun; i++) {
            if (akun[i].namaChannel.equalsIgnoreCase(channel)) {
                return akun[i];
            }
        }
        return null;
    }
    // ================= VALIDATOR =================

    // ================= BUAT AKUN =================
    static void buatAkun(Scanner input) {
        header("BUAT AKUN");

        if (jumlahAkun >= akun.length) {
            System.out.println("Penyimpanan akun penuh!");
            return;
        }

        AkunYoutube a = new AkunYoutube();
        a.namaUser = inputString(input, "Nama User    : ");
        a.namaChannel = inputString(input, "Nama Channel : ");
        a.email = inputEmail(input);
        a.status = inputString(input, "Status (silver/gold/platinum): ");
        a.saldo = 0;

        akun[jumlahAkun++] = a;
        System.out.println("Akun berhasil dibuat!");
    }
    // ================= BUAT AKUN =================

	
	// ================= EDIT AKUN =================
	static void editAkun(Scanner input) {
		header("EDIT AKUN");

		String channel = inputString(input, "Nama Channel: ");
		AkunYoutube a = cariChannel(channel);

		if (a == null) {
			System.out.println("Channel tidak ditemukan!");
			return;
		}

		a.namaChannel = inputString(input, "Nama Channel Baru: ");
		a.namaUser = inputString(input, "Nama User Baru   : ");
		a.email = inputEmail(input);
		a.status = inputString(input, "Status Baru (silver/gold/platinum): ");

		System.out.println("Akun berhasil diedit!");
	}
	// ================= EDIT AKUN =================

	// ================= HAPUS AKUN =================
	static void hapusAkun(Scanner input) {
		header("HAPUS AKUN");

		String channel = inputString(input, "Nama Channel: ");

		for (int i = 0; i < jumlahAkun; i++) {
			if (akun[i].namaChannel.equalsIgnoreCase(channel)) {

				// geser data akun
				for (int j = i; j < jumlahAkun - 1; j++) {
					akun[j] = akun[j + 1];
				}

				akun[--jumlahAkun] = null;
				System.out.println("Akun berhasil dihapus!");
				return;
			}
		}

		System.out.println("Channel tidak ditemukan!");
	}
	// ================= HAPUS AKUN =================

    // ================= TAMBAH VIDEO =================
    static void tambahVideo(Scanner input) {
        header("TAMBAH VIDEO");

        String channel = inputString(input, "Nama Channel: ");
        AkunYoutube a = cariChannel(channel);

        if (a == null) {
            System.out.println("Channel tidak ditemukan!");
            return;
        }

        if (a.jumlahVideo >= a.videos.length) {
            System.out.println("Kapasitas video penuh!");
            return;
        }

        String judul = inputString(input, "Judul Video: ");
        int durasi = inputInt(input, "Durasi (menit): ");
        String tanggal = inputString(input, "Tanggal Publish (YYYY-MM-DD): ");

        a.videos[a.jumlahVideo++] = new Video(judul, durasi, 0, tanggal);
        System.out.println("Video berhasil ditambahkan!");
    }
    // ================= TAMBAH VIDEO =================

    // ================= EDIT VIDEO =================
    static void editVideo(Scanner input) {
        header("EDIT VIDEO");

        String channel = inputString(input, "Nama Channel: ");
        AkunYoutube a = cariChannel(channel);

        if (a == null) {
            System.out.println("Channel tidak ditemukan!");
            return;
        }

        String cari = inputString(input, "Judul Video Lama: ");
        for (int i = 0; i < a.jumlahVideo; i++) {
            Video v = a.videos[i];
            if (v.judul.equalsIgnoreCase(cari)) {
                v.judul = inputString(input, "Judul Baru: ");
                v.durasi = inputInt(input, "Durasi Baru: ");
                v.tanggalPublish = inputString(input, "Tanggal Publish Baru: ");
                System.out.println("Video berhasil diedit!");
                return;
            }
        }
        System.out.println("Video tidak ditemukan!");
    }
    // ================= EDIT VIDEO =================

    // ================= HAPUS VIDEO =================
    static void hapusVideo(Scanner input) {
        header("HAPUS VIDEO");

        String channel = inputString(input, "Nama Channel: ");
        AkunYoutube a = cariChannel(channel);

        if (a == null) {
            System.out.println("Channel tidak ditemukan!");
            return;
        }

        String judul = inputString(input, "Judul Video: ");
        for (int i = 0; i < a.jumlahVideo; i++) {
            if (a.videos[i].judul.equalsIgnoreCase(judul)) {
                for (int j = i; j < a.jumlahVideo - 1; j++) {
                    a.videos[j] = a.videos[j + 1];
                }
                a.videos[--a.jumlahVideo] = null;
                System.out.println("Video berhasil dihapus!");
                return;
            }
        }
        System.out.println("Video tidak ditemukan!");
    }
    // ================= HAPUS VIDEO =================

    // ================= SORT & DISPLAY =================
    static void sortVideoByTanggal(AkunYoutube a) {
        for (int i = 0; i < a.jumlahVideo - 1; i++) {
            for (int j = 0; j < a.jumlahVideo - i - 1; j++) {
                if (a.videos[j].tanggalPublish
                        .compareTo(a.videos[j + 1].tanggalPublish) > 0) {
                    Video temp = a.videos[j];
                    a.videos[j] = a.videos[j + 1];
                    a.videos[j + 1] = temp;
                }
            }
        }
    }

    // ================= DETAIL AKUN =================
    static void tampilkanDetailAkun(AkunYoutube a) {
        sortVideoByTanggal(a);

        header("DETAIL AKUN");
        System.out.println("Channel : " + a.namaChannel);
        System.out.println("Status  : " + a.status.toUpperCase());
        System.out.println("Saldo   : Rp " + a.saldo);
        line();
        System.out.println("DAFTAR VIDEO");

        if (a.jumlahVideo == 0) {
            System.out.println("(Belum ada video)");
            return;
        }

        for (int i = 0; i < a.jumlahVideo; i++) {
            Video v = a.videos[i];
            System.out.println((i + 1) + ". " + v.judul);
            System.out.println("   Publish : " + v.tanggalPublish);
            System.out.println("   Durasi  : " + v.durasi + " menit");
            System.out.println("   Tayang  : " + v.jumlahTayang);
            line();
        }
    }
    // ================= DETAIL AKUN =================
	
	
    // ================= SORT & DISPLAY =================
	
	// ================= CARI AKUN =================
    static void cariAkunByChannelAtauStatus(Scanner input) {
        header("CARI AKUN");

        String key = inputString(input,
                "Masukkan Nama Channel / Status: ");

        boolean ketemu = false;
        for (int i = 0; i < jumlahAkun; i++) {
            AkunYoutube a = akun[i];
            if (a.namaChannel.equalsIgnoreCase(key)
                    || a.status.equalsIgnoreCase(key)) {
                tampilkanDetailAkun(a);
                ketemu = true;
            }
        }

        if (!ketemu) {
            System.out.println("Akun tidak ditemukan!");
        }
    }
    // ================= CARI AKUN =================

    // ================= MONETISASI =================
    static void monetisasi(Scanner input) {
        header("MONETISASI VIDEO");

        String channel = inputString(input, "Nama Channel: ");
        AkunYoutube a = cariChannel(channel);

        if (a == null) {
            System.out.println("Channel tidak ditemukan!");
            return;
        }

        String judul = inputString(input, "Judul Video: ");
        for (int i = 0; i < a.jumlahVideo; i++) {
            Video v = a.videos[i];
            if (v.judul.equalsIgnoreCase(judul)) {
                int tayang = inputInt(input, "Jumlah Tayang: ");
                v.jumlahTayang += tayang;

                int rate = a.status.equalsIgnoreCase("silver") ? 1000 :
                           a.status.equalsIgnoreCase("gold") ? 2000 : 5000;

                a.saldo += tayang * rate;
                System.out.println("Saldo sekarang: Rp " + a.saldo);
                return;
            }
        }
        System.out.println("Video tidak ditemukan!");
    }
    // ================= MONETISASI =================

    // ================= MAIN =================
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int menu;

	do {
		header("YouTube AdSense System");

		// ===== MENU AKUN =====
		System.out.println("1. Buat Akun");
		System.out.println("2. Edit Akun");
		System.out.println("3. Hapus Akun");

		// ===== MENU VIDEO =====
		System.out.println("4. Tambah Video");
		System.out.println("5. Edit Video");
		System.out.println("6. Hapus Video");

		// ===== LAINNYA =====
		System.out.println("7. Monetisasi Video");
		System.out.println("8. Cari Akun (Channel / Status)");
		System.out.println("9. Exit");
		line();

		menu = inputInt(input, "Pilih menu [1-9]: ");

		switch (menu) {
			// ===== AKUN =====
			case 1:
				buatAkun(input); 
				break;
			case 2:
				editAkun(input); 
				break;
			case 3:
				hapusAkun(input); 
				break;
			// ===== VIDEO =====
			case 4:
				tambahVideo(input); 
				break;
			case 5:
				editVideo(input); 
				break;
			case 6:
				hapusVideo(input); 
				break;
			// ===== LAINNYA =====
			case 7:
				monetisasi(input); break;
			case 8:
				cariAkunByChannelAtauStatus(input); break;
			case 9:
				System.out.println("Terima kasih. Program selesai."); break;
			default:
				System.out.println("Menu tidak valid!");
		}

	} while (menu != 9);


    }
    // ================= MAIN =================
}
