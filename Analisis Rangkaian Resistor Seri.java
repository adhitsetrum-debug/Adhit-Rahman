import java.util.Scanner;
import java.util.Locale;

public class AnalisisResistorSeri {

    static Scanner input = new Scanner(System.in);

    // Method untuk membaca angka positif
    static double bacaAngkaPositif(String pesan) {
        double angka;

        while (true) {
            System.out.print(pesan);
            String data = input.nextLine();

            try {
                angka = Double.parseDouble(data.replace(',', '.'));

                if (angka > 0 && Double.isFinite(angka)) {
                    return angka;
                } else {
                    System.out.println(
                        "Error: Nilai harus lebih besar dari 0!"
                    );
                }

            } catch (NumberFormatException e) {
                System.out.println(
                    "Error: Masukkan angka yang benar!"
                );
            }
        }
    }

    // Method untuk membaca jumlah resistor
    static int bacaJumlahResistor() {
        int jumlah;

        while (true) {
            System.out.print("Masukkan jumlah resistor (1-20): ");
            String data = input.nextLine();

            try {
                jumlah = Integer.parseInt(data);

                if (jumlah >= 1 && jumlah <= 20) {
                    return jumlah;
                } else {
                    System.out.println(
                        "Error: Jumlah resistor harus 1 sampai 20!"
                    );
                }

            } catch (NumberFormatException e) {
                System.out.println(
                    "Error: Masukkan bilangan bulat!"
                );
            }
        }
    }

    // Method untuk menghitung rangkaian resistor seri
    static void hitungResistorSeri() {

        System.out.println("\n==================================");
        System.out.println("   PERHITUNGAN RESISTOR SERI");
        System.out.println("====================================");

        // Input jumlah resistor
        int jumlah = bacaJumlahResistor();

        // Membuat array untuk menyimpan nilai resistor
        double[] resistor = new double[jumlah];

        double totalResistansi = 0;

        // Input nilai setiap resistor
        for (int i = 0; i < jumlah; i++) {

            System.out.println("\nResistor ke-" + (i + 1));

            resistor[i] = bacaAngkaPositif(
                "Masukkan nilai resistor (Ohm): "
            );

            // Menjumlahkan seluruh resistansi
            totalResistansi += resistor[i];
        }

        // Input tegangan sumber
        double teganganSumber = bacaAngkaPositif(
            "\nMasukkan tegangan sumber (Volt): "
        );

        // Menghitung arus rangkaian
        double arus = teganganSumber / totalResistansi;

        // Menampilkan hasil perhitungan
        System.out.println("\n==================================");
        System.out.println("       HASIL PERHITUNGAN");
        System.out.println("==================================");

        System.out.println("Jumlah resistor : " + jumlah);

        // Menampilkan nilai masing-masing resistor
        for (int i = 0; i < jumlah; i++) {
            System.out.printf(
                "Resistor R%d    : %.2f Ohm%n",
                (i + 1), resistor[i]
            );
        }

        System.out.println("----------------------------------");

        System.out.printf(
            "Resistansi Total: %.2f Ohm%n",
            totalResistansi
        );

        System.out.printf(
            "Tegangan Sumber : %.2f Volt%n",
            teganganSumber
        );

        System.out.printf(
            "Arus Rangkaian  : %.4f Ampere%n",
            arus
        );

        System.out.println("----------------------------------");
        System.out.println("PEMBAGIAN TEGANGAN SETIAP RESISTOR");

        // Menghitung tegangan pada setiap resistor
        for (int i = 0; i < jumlah; i++) {

            double teganganResistor = arus * resistor[i];

            System.out.printf(
                "Tegangan R%d    : %.2f Volt%n",
                (i + 1), teganganResistor
            );
        }

        System.out.println("==================================");
    }

    // Method untuk menampilkan informasi program
    static void informasiProgram() {

        System.out.println("\n==================================");
        System.out.println("       INFORMASI PROGRAM");
        System.out.println("==================================");

        System.out.println("Nama Program : Analisis Resistor Seri");
        System.out.println("Bahasa       : Java");
        System.out.println("Jenis        : Rangkaian Seri");

        System.out.println("\nRumus yang digunakan:");
        System.out.println("1. Rtotal = R1 + R2 + ... + Rn");
        System.out.println("2. I = V / Rtotal");
        System.out.println("3. Vn = I x Rn");

        System.out.println("\nKeterangan:");
        System.out.println("Rtotal = Resistansi total (Ohm)");
        System.out.println("I      = Arus listrik (Ampere)");
        System.out.println("V      = Tegangan sumber (Volt)");
        System.out.println("Vn     = Tegangan setiap resistor (Volt)");

        System.out.println("==================================");
    }

    // Method utama program
    public static void main(String[] args) {

        input.useLocale(Locale.US);

        int pilihan;

        // Perulangan menu utama
        do {

            System.out.println("\n==================================");
            System.out.println("    ANALISIS RANGKAIAN RESISTOR");
            System.out.println("                SERI");
            System.out.println("==================================");
            System.out.println("1. Hitung Rangkaian Resistor Seri");
            System.out.println("2. Informasi Program");
            System.out.println("3. Keluar");
            System.out.println("==================================");

            System.out.print("Pilih menu: ");
            String data = input.nextLine();

            try {
                pilihan = Integer.parseInt(data);
            } catch (NumberFormatException e) {
                pilihan = 0;
            }

            // Percabangan berdasarkan pilihan menu
            switch (pilihan) {

                case 1:
                    hitungResistorSeri();
                    break;

                case 2:
                    informasiProgram();
                    break;

                case 3:
                    System.out.println(
                        "\nTerima kasih telah menggunakan program."
                    );
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println(
                        "\nError: Pilihan menu tidak tersedia!"
                    );
                    break;
            }

        } while (pilihan != 3);

        input.close();
    }
}
