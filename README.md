Latar Belakang

Rangkaian listrik merupakan salah satu materi penting dalam bidang elektronika yang mempelajari hubungan antara arus, tegangan, dan hambatan listrik. Salah satu jenis rangkaian listrik yang sering digunakan adalah rangkaian resistor seri. Rangkaian resistor seri merupakan susunan beberapa resistor yang dihubungkan secara berurutan dalam satu jalur sehingga arus listrik yang mengalir pada setiap resistor memiliki nilai yang sama. Pada rangkaian ini, nilai resistansi total diperoleh dengan menjumlahkan seluruh nilai hambatan resistor yang digunakan.

Dalam mempelajari rangkaian resistor seri, diperlukan pemahaman mengenai cara menghitung resistansi total, kuat arus, dan pembagian tegangan pada setiap resistor. Perhitungan tersebut dapat dilakukan menggunakan Hukum Ohm dan rumus rangkaian seri. Namun, proses perhitungan secara manual membutuhkan ketelitian agar hasil yang diperoleh sesuai dengan rumus yang digunakan. Oleh karena itu, diperlukan suatu program komputer yang dapat membantu melakukan perhitungan secara lebih mudah, cepat, dan terstruktur.

Seiring dengan perkembangan teknologi, bahasa pemrograman Java dapat dimanfaatkan untuk membuat program perhitungan rangkaian listrik. Java memiliki berbagai fitur, seperti variabel, tipe data, array, percabangan, perulangan, dan method yang dapat digunakan untuk mengolah data serta menjalankan proses perhitungan. Penggunaan fitur tersebut juga dapat membantu memahami penerapan konsep dasar algoritma dan pemrograman dalam menyelesaikan permasalahan di bidang elektronika.

Berdasarkan hal tersebut, dibuatlah program Analisis Rangkaian Resistor Seri menggunakan bahasa pemrograman Java. Program ini dirancang untuk menerima masukan berupa jumlah resistor, nilai setiap resistor, dan tegangan sumber. Selanjutnya, program akan menghitung resistansi total, kuat arus rangkaian, serta tegangan pada masing-masing resistor. Program juga dilengkapi dengan menu informasi, validasi input, dan perulangan menu agar pengguna dapat melakukan perhitungan kembali tanpa harus menjalankan ulang program. Dengan adanya program ini, diharapkan proses pembelajaran mengenai rangkaian resistor seri menjadi lebih mudah dipahami serta dapat meningkatkan pemahaman dalam penerapan algoritma dan pemrograman.

Algoritma Analisis Rangkaian Resistor Seri

1.	Mulai.
2.	Deklarasikan variabel yang digunakan, yaitu pilihan, jumlahResistor, resistor[], totalResistansi, teganganSumber, dan arus.
3.	Tampilkan menu utama program yang terdiri dari:

	  ◉ Menu 1: Menghitung rangkaian resistor seri.
  	
	  ◉ Menu 2: Menampilkan informasi program.
  	
	  ◉ Menu 3: Keluar dari program.
  	
4.	Masukkan pilihan menu dari pengguna.
5.	Periksa pilihan menu yang dimasukkan:
	
	   ◉ Jika memilih menu 1, lanjutkan ke proses perhitungan.
  	
	   ◉ Jika memilih menu 2, tampilkan informasi dan rumus rangkaian resistor seri.
  	
	   ◉ Jika memilih menu 3, tampilkan pesan bahwa program selesai, kemudian akhiri program.
  	
	   ◉ Jika pilihan tidak sesuai, tampilkan pesan bahwa pilihan tidak valid.
  	
6.	Jika pengguna memilih menu 1, masukkan jumlah resistor yang akan dihitung
7.	Periksa jumlah resistor. Jika jumlah kurang dari 1 atau lebih dari 20, tampilkan pesan kesalahan dan minta pengguna memasukkan jumlah kembali.
8.	Siapkan tempat penyimpanan nilai resistor dalam bentuk array sesuai jumlah yang dimasukkan.
9.	Atur nilai awal resistansi total menjadi 0.
10.	Masukkan nilai setiap resistor secara berurutan, mulai dari resistor pertama hingga resistor terakhir.
11.	Periksa setiap nilai resistor. Jika nilai kurang dari atau sama dengan 0, tampilkan pesan kesalahan dan minta pengguna memasukkan nilai kembali.
12.	Tambahkan setiap nilai resistor ke dalam resistansi total menggunakan perulangan.
13.	Setelah semua nilai resistor dimasukkan, masukkan nilai tegangan sumber.
14.	Periksa nilai tegangan sumber. Jika nilai kurang dari atau sama dengan 0, tampilkan pesan kesalahan dan minta pengguna memasukkan nilai kembali.
15.	Hitung kuat arus rangkaian menggunakan rumus:
		I=V/R"total"  
16.	Hitung tegangan pada setiap resistor menggunakan rumus:
		Vn=I×Rn
17.	Tampilkan hasil perhitungan berupa jumlah resistor, nilai setiap resistor, resistansi total, tegangan sumber, kuat arus, dan tegangan pada masing-masing resistor.
18.	Jika pengguna memilih menu 2, tampilkan informasi program beserta rumus perhitungan rangkaian resistor seri.
19.	Jika pengguna memilih menu 1 atau 2, tampilkan kembali menu utama agar pengguna dapat memilih proses berikutnya.
20.	Jika pengguna memilih menu 3, akhiri perulangan dan hentikan program.
21. Selesai.

Flowchart
<img width="953" height="1454" alt="image" src="https://github.com/user-attachments/assets/0bf74ba4-e7e1-463f-8822-89502ddaa262" />

