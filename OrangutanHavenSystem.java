/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.stbhinnka.pbopraktik2.orangutanhaven;



// ============================================================
// 1. SUPERCLASS ABSTRAK ORANGUTAN
// ============================================================

abstract class OrangUtan {
    
    private String nama;
    private char jenisKelamin;
    private String ciriKhasRambut;
    private String deskripsiWajah;
    private String kondisiKhusus;
    private int usia;
    
    public OrangUtan(String nama, char jenisKelamin, String ciriKhasRambut, 
                     String deskripsiWajah, String kondisiKhusus, int usia) {
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.ciriKhasRambut = ciriKhasRambut;
        this.deskripsiWajah = deskripsiWajah;
        this.kondisiKhusus = kondisiKhusus;
        setUsia(usia);
    }
    
    public abstract void tampilkanInfo();
    
    public void identifikasi(String warnaRambut) {
        System.out.println("Ciri fisik: Warna rambut " + warnaRambut);
    }
    
    public void identifikasi(String warnaRambut, String bentukWajah) {
        System.out.println("Ciri fisik: Rambut " + warnaRambut + ", wajah " + bentukWajah);
    }
    
    public String getNama() {
        return nama;
    }
    
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            System.out.println("Error: Nama tidak boleh kosong!");
        } else {
            this.nama = nama;
        }
    }
    
    public char getJenisKelamin() {
        return jenisKelamin;
    }
    
    public String getCiriKhasRambut() {
        return ciriKhasRambut;
    }
    
    public String getDeskripsiWajah() {
        return deskripsiWajah;
    }
    
    public String getKondisiKhusus() {
        return kondisiKhusus;
    }
    
    public int getUsia() {
        return usia;
    }
    
    public void setUsia(int usia) {
        if (usia < 0) {
            System.out.println("Data usia tidak valid (ditetapkan ke 0)");
            this.usia = 0;
        } else {
            this.usia = usia;
        }
    }
    
    public String getJenisKelaminLengkap() {
        return (jenisKelamin == 'J' || jenisKelamin == 'j') ? "Jantan" : "Betina";
    }
}

// ============================================================
// 2. SUBCLASS SUMATERA
// ============================================================
class Sumatera extends OrangUtan {
    
    private boolean memilikiCheekpads;
    private boolean memilikiCekunganJidat;
    
    public Sumatera(String nama, char jenisKelamin, String ciriKhasRambut, 
                    String deskripsiWajah, String kondisiKhusus, int usia, 
                    boolean memilikiCheekpads, boolean memilikiCekunganJidat) {
        super(nama, jenisKelamin, ciriKhasRambut, deskripsiWajah, kondisiKhusus, usia);
        this.memilikiCheekpads = memilikiCheekpads;
        this.memilikiCekunganJidat = memilikiCekunganJidat;
    }
    
    public boolean isMemilikiCheekpads() {
        return memilikiCheekpads;
    }
    
    public boolean isMemilikiCekunganJidat() {
        return memilikiCekunganJidat;
    }
    
    @Override
    public void tampilkanInfo() {
        System.out.println("========================================");
        System.out.println("Nama               : " + getNama());
        System.out.println("Spesies            : Sumatera (Pongo abelii)");
        System.out.println("Jenis Kelamin      : " + getJenisKelaminLengkap());
        System.out.println("Usia               : " + getUsia() + " tahun");
        System.out.println("Ciri Khas Rambut   : " + getCiriKhasRambut());
        System.out.println("Deskripsi Wajah    : " + getDeskripsiWajah());
        System.out.println("Cheekpads          : " + (memilikiCheekpads ? "Ya" : "Tidak"));
        System.out.println("Cekungan Jidat     : " + (memilikiCekunganJidat ? "Ya" : "Tidak"));
        System.out.println("Kondisi Khusus     : " + getKondisiKhusus());
        System.out.println("========================================");
    }
}

// ============================================================
// 3. SUBCLASS TAPANULI
// ============================================================
class Tapanuli extends OrangUtan {
    
    private String teksturRambut;
    private boolean memilikiKumisLebat;
    private String warnaKumis;
    
    public Tapanuli(String nama, char jenisKelamin, String ciriKhasRambut, 
                    String deskripsiWajah, String kondisiKhusus, int usia, 
                    String teksturRambut, boolean memilikiKumisLebat, String warnaKumis) {
        super(nama, jenisKelamin, ciriKhasRambut, deskripsiWajah, kondisiKhusus, usia);
        this.teksturRambut = teksturRambut;
        this.memilikiKumisLebat = memilikiKumisLebat;
        this.warnaKumis = warnaKumis;
    }
    
    public String getTeksturRambut() {
        return teksturRambut;
    }
    
    public boolean isMemilikiKumisLebat() {
        return memilikiKumisLebat;
    }
    
    public String getWarnaKumis() {
        return warnaKumis;
    }
    
    @Override
    public void tampilkanInfo() {
        System.out.println("========================================");
        System.out.println("Nama               : " + getNama());
        System.out.println("Spesies            : Tapanuli (Pongo tapanuliensis)");
        System.out.println("Jenis Kelamin      : " + getJenisKelaminLengkap());
        System.out.println("Usia               : " + getUsia() + " tahun");
        System.out.println("Ciri Khas Rambut   : " + getCiriKhasRambut());
        System.out.println("Deskripsi Wajah    : " + getDeskripsiWajah());
        System.out.println("Tekstur Rambut     : " + teksturRambut);
        System.out.println("Kumis Lebat        : " + (memilikiKumisLebat ? "Ya" : "Tidak"));
        System.out.println("Warna Kumis        : " + warnaKumis);
        System.out.println("Kondisi Khusus     : " + getKondisiKhusus());
        System.out.println("========================================");
    }
}

// ============================================================
// 4. MAIN CLASS
// ============================================================
public class OrangutanHavenSystem {
    
    public static void main(String[] args) {
        
        OrangUtan[] daftar = new OrangUtan[6];
        
        // 1. KRISMON - Sumatera, Jantan
        daftar[0] = new Sumatera(
            "Krismon",
            'J',
            "Cokelat kemerahan cukup tebal",
            "Cenderung gelap dengan ekspresi tenang",
            "Mengalami kelemahan fisik parah akibat dikurung 19 tahun di kandang sempit",
            30,
            true,
            true
        );
        
        // 2. LEUSER - Sumatera, Jantan
        daftar[1] = new Sumatera(
            "Leuser",
            'J',
            "Cokelat kemerahan terang",
            "Lebar khas orangutan dewasa, cekung di tengah jidat",
            "Buta total akibat ditembak 62 kali",
            27,
            true,
            true
        );
        
        // 3. FAHZREN - Sumatera, Jantan
        daftar[2] = new Sumatera(
            "Fahzren",
            'J',
            "Cokelat tua, tekstur agak kasar",
            "Lebih ramping, cekung di jidat hampir tak terlihat",
            "Bekas hewan sirkus, kondisi fisik baik",
            28,
            true,
            false
        );
        
        // 4. DINA - Sumatera, Betina
        daftar[3] = new Sumatera(
            "Dina",
            'B',
            "Cokelat kemerahan halus",
            "Kecil dan lembut (ciri betina)",
            "Buta, pernah lumpuh total dari leher ke bawah, kini mobilitas 100% pulih",
            11,
            false,
            false
        );
        
        // 5. LEWIS - Sumatera, Jantan
        daftar[4] = new Sumatera(
            "Lewis",
            'J',
            "Cokelat kemerahan",
            "Besar dan kuat, cekung lebih dalam di jidat",
            "Ditembak 40 kali, penglihatan tidak kembali meski mobilitas pulih",
            35,
            true,
            true
        );
        
        // 6. DEK NONG - Sumatera, Betina
        daftar[5] = new Sumatera(
            "Dek Nong",
            'B',
            "Cokelat kemerahan",
            "Agak pucat dengan ekspresi lembut, tubuh terlihat lebih tua",
            "Pergelangan tangan kiri bengkok permanen & masalah artritis",
            27,
            false,
            false
        );
        
        // Tampilkan semua data
        for (OrangUtan o : daftar) {
            o.tampilkanInfo();
            o.identifikasi(o.getCiriKhasRambut(), o.getDeskripsiWajah());
            System.out.println();
        }
    }
}
