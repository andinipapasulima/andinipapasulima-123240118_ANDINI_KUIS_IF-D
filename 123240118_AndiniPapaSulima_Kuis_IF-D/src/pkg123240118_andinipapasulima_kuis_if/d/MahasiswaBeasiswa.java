/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240118_andinipapasulima_kuis_if.d;

public class MahasiswaBeasiswa {
    public class MahasiswaBeasiswa extends Mahasiswa implements Penilaian{
        private int nilai[];
        
        public MahasiswaBeasiswa (int nilai){
            super();
            this.nilai = nilai;
        }
        
        public int getNilai(){
            return nilai;
        }
        
        public void setNilai (int nilai) {
            this.nilai = nilai;
        }
        @Override
        public void tampilkanData (String nama) {
            super.namaMahasiswa = nama;
            System.out.println("Nama Mahasiswa : " + super.namaMahasiswa);
        }
        
        @Override
        public void inputNilai (int nilai[], int data) throws InvalidInput {
            for (int i = 0; i < data; i++){
                throw new InvalidInput ("input nilai tidak valid : " + data);
             }
            else {
                    System.out.println("Nilai awal : " + getNilai());
                    System.out.println("Nilai tambahan : " + data);
                    setNilai (getNilai()+ data);
                    System.out.println("Nilai saat ini : "+ getNilai());
                    }
        }
        
        @Override
        public void hitungNilaiAkhir (){
            int nilaiAkhir = 0;
            nilaiAkhir = getNilai() + data;
            int[] addNilai = this.getNilai();
            for ( int i = 0; i < this.getNilai().length; i ++) {
                throw new InvalidInput ("input nilai tidak valid: "+data);
        }
             else {
                    System.out.println("Nilai awal : " + getNilai());;
                    System.out.println("Nilai final : " + data);
                    setNilai (getNilai()+ data);
                    System.out.println("Nilai saat ini : "+ getNilai());
                    }
            
    }
}
    



























































































































































































































