
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;

public class PencatatWaktuLaptop {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pilihan;

        DateTimeFormatter format =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        do {
            System.out.println("\n================================");
            System.out.println(" SISTEM PENCATAT WAKTU LAPTOP");
            System.out.println("================================");
            System.out.println("1. Mulai Penggunaan Laptop");
            System.out.println("2. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {

                // Mencatat waktu mulai
                LocalDateTime waktuMulai =
                    LocalDateTime.now();

                System.out.println("\nLaptop mulai digunakan.");
                System.out.println("Waktu mulai: "
                    + waktuMulai.format(format));

                System.out.println(
                    "Tekan ENTER untuk mengakhiri penggunaan."
                );

                input.nextLine();

                // Mencatat waktu selesai
                LocalDateTime waktuSelesai =
                    LocalDateTime.now();

                // Menghitung durasi penggunaan
                Duration durasi = Duration.between(
                    waktuMulai, waktuSelesai
                );

                long totalDetik = durasi.getSeconds();

                long jam = totalDetik / 3600;
                long menit = (totalDetik % 3600) / 60;
                long detik = totalDetik % 60;

                // Menampilkan hasil
                System.out.println("\n================================");
                System.out.println(" HASIL PENCATATAN WAKTU");
                System.out.println("================================");

                System.out.println("Waktu Mulai   : "
                    + waktuMulai.format(format));

                System.out.println("Waktu Selesai : "
                    + waktuSelesai.format(format));

                System.out.println("Durasi        : "
                    + jam + " jam "
                    + menit + " menit "
                    + detik + " detik");

                System.out.println("================================");

            } else if (pilihan == 2) {

                System.out.println(
                    "Program pencatat waktu selesai."
                );

            } else {

                System.out.println(
                    "Pilihan tidak tersedia!"
                );
            }

        } while (pilihan != 2);

        input.close();
    }
}
