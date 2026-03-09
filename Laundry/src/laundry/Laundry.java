/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package laundry;

import java.util.Scanner;
import java.util.ArrayList;

class Pesanan {

    Pelanggan namaPemesan;
    PaketCuci paket;
    double total;

    Pesanan(Pelanggan namaPemesan, PaketCuci paket, double total) {
        this.namaPemesan = namaPemesan;
        this.paket = paket;
        this.total = total;
    }
}

public class Laundry {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        ArrayList<Pesanan> rekap = new ArrayList<>();
        while (true) {
            System.out.println("\n\u001B[34m=== Sistem Manajemen Laundry ===\u001B[0m");
            System.out.println("1. Tambah Pesanan");
            System.out.println("2. Keluar");
            System.out.print("Pilih Menu : ");
            int pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                try {
                    System.out.println("\n\u001B[36m--- Data Pelanggan ---\u001B[0m");
                    System.out.print("Nama\t\t: ");
                    String namaPelanggan = input.nextLine();
                    System.out.print("Nomor Telepon\t: ");
                    String noPelanggan = input.nextLine();

                    if (!noPelanggan.matches("[0-9]+")) {
                        throw new Exception("Nomor Telepon Harus Angka!");
                        
                    }

                    Pelanggan Pelanggan = new Pelanggan(namaPelanggan, noPelanggan);

                    System.out.println("\n\u001B[36m--- Data Paket ---\u001B[0m");
                    System.out.print("Harga Dasar\t: ");
                    double harga = input.nextInt();
                    if (harga<=0) {
                        throw new Exception("Harga Harus Lebih dari 0!");
                    }
                    System.out.println("1. Regular");
                    System.out.println("2. Express");
                    System.out.print("Pilih Paket : ");
                    int pilih = input.nextInt();

                    PaketCuci paket;
                    if (pilih == 1) {
                        paket = new CuciRegular(harga);
                    } else if (pilih == 2) {
                        paket = new CuciExpress(harga);
                    } else {
                        System.out.println("\n\u001B[31m[!] Invalid Input!\n\u001B[0m");
                        continue;
                    }
                    double total = paket.hitungTotalBiaya();
                    rekap.add(new Pesanan(Pelanggan, paket, total));

                    System.out.println("\u001B[32m[OK] Berhasil menyimpan data\u001B[0m");
                } catch (DataPaketTidakValidException e) {
                    System.out.println("\u001B[31m[ERROR] " + e.getMessage() + "\u001B[0m");
                } catch (Exception e) {
                    System.out.println("\n\u001B[31m[!] "+e.getMessage()+"\n\u001B[0m");
//                    input.nextLine();
                }
            }
            else if (pilihan == 2) {
                break;
            } else {
                System.out.println("\n\u001B[31m[!] Invalid Input!\n\u001B[0m");
            }
        }
        if (rekap.isEmpty()) {
            System.out.println("\n\u001B[31m[!] Pesanan Masih Kosong!\n\u001B[0m");
        } else {
            System.out.println("\n\u001B[34m============ Rekap Pesanan ============\u001B[0m");
            for (Pesanan p : rekap) {
                System.out.println("Nama  : " + p.namaPemesan.getNama());
                System.out.println("Paket : " + p.paket.getNamaPaket());
                System.out.println("Total : Rp" + String.format("%,.0f", p.total));
                if (p.paket instanceof LayananAntar) {
                    System.out.println("Antar : " + "\u001B[32mLayanan Antar-Jemput Gratis LaundryKita\u001B[0m");
                } else {
                    System.out.println("Antar : " + "-");
                }
                System.out.println("---------------------------------------");

            }
        }

    }

}
