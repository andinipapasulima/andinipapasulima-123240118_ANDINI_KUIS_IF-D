/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240118_andinipapasulima_kuis_if.d;


public class Main {
    public static void main(String[] args) {
        
       try {

            RekeningTabungan tabungan = new RekeningTabungan();
            MahasiswaReguler reguler = new MahasiswaReguler();
            MahasiswaBeasiswa beasiswa = new MahasiswaBeasiswa();
            RekeningPinjaman pinjaman = new RekeningPinjaman();

            reguler.tampilkanData("Andini");
            reguler.setNilai(0);

            reguler.inputNilai(50);
            reguler.nilaiAkhir(30);

            System.out.println("---------------------");

            beasiswa.tampilkanData("Farel");
            beasiswa.setNilai(0);

            beasiswa.inputNilai(10);
            beasiswa.nilaiAkhir(50);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
}
