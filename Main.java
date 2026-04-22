public class Main{
    public static void main(String[] args) {
        Produk p = new Produk("baju", "pakaian",3500,100);

        System.out.println(p.getNama());
        System.out.println(p.getHarga());

        p.setHarga(20000.0);
        System.out.println(p.getHarga());
        // System.out.println(p.nama);

    }
}