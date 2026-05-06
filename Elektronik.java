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
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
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
