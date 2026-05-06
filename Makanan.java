public class Makanan extends Produk {
    private int expired;
    private String Kedaluwarsa;
    private String kategori;
    public Makanan(String nama,  double harga, int stok) {
        super(nama,  harga, stok);
        this.expired = expired; 
    }
    public void tampilkanData(){
            super.tampilInfo();
            System.out.println("Masa Expired: " + expired + "Hari");

        }

        public void setExpired(int expired) {
            if(expired < 0){
                System.out.println("Masa Expired Tidak Boleh Negatif");
            }else{
                this.expired = expired;
            }
        }
}