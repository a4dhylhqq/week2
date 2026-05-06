public class Elektronik extends Produk {
    private String merek;
    private int garansiTahun;
    private static final double PPN = 0.11;

    public Elektronik(String nama,  double harga, int stok) {
        super(nama, harga, stok);
        this.merek = merek;
        this.garansiTahun = garansiTahun;

    }

    public String getMerek(){
        return merek;
    }
    public int getGaransiTahun(){
        return garansiTahun;
    }


    @Override
    public void  tampilInfo(){
        System.out.println("[ELEKTRONIK]");
        System.out.println("Nama : " + getNama());
        System.out.println("Merek : " + merek);
        System.out.println("Garansi :" + garansiTahun + "tahun");
        System.out.println("--------");

    }
    public double hitungDiskon(int jumlahBeli, double persenPajak) {
        return hitungTotalHarga(jumlahBeli) * hitungPajak(jumlahBeli);
    }
    
    public double hitungDiskon(int jumlahBeli){
        return hitungTotalHarga(jumlahBeli) + hitungPajak(jumlahBeli);
    }

    @Override
    public double hitungPajak(double harga){
        return harga * 0.20;
    }
        public void tampilkanData(){
            super.tampilInfo();
            System.out.println("Masa Expired: " + garansi + "Hari");

        }

        public void setGaransi(int garansi) {
            if(garansi <= 0){
                System.out.println("Masa Expired Tidak Boleh Negatif");
            }else{
                this.garansi = garansi;
            }
        }
    
}
