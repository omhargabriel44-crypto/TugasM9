import java.util.Scanner;
public class latianFungsiM9 {
    // fungsi adalah blok kode yang dirancang untuk melakukan tugas tertentu dan mengembalikan sebuah nilai (return
    //value) ke class pemanggil setelah dieksekusi
    //jika ada tipe data nya dan return nya berarti itu fungsi
    // return itu guna nya untuk mengembalikan nilai
    // fungsi biasanya untuk penghitungan arit matika
    // parameter = variabel tampung sementara pada sebuah fungsi 
    // untuk memanggil fungsi di dalam foid main (psvm)
    // untuk membuat fungsi harus di luar main 
   
    // studi kasus hitung luas persegi panjang

   
   // variabel clas level = variabel dibaca/digunakan di semua blok kode
   // keyword sattik
   static int pj,lb;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // di sini untuk memanggil fungsi 
        
        // cara 1
        int panjang, lebar = 0; // gabisa sama parameter fungsi karna parameter nya ga bisa di pinjam pinjam

        System.out.println(" Massukan Panjang (cm) : ");
        panjang = sc.nextInt();

        System.out.println("Masukan Lebar (cm) : ");
        lebar = sc.nextInt();
        System.out.println();// baris kosong 

        // memanggil fungsi 
        System.out.println("luas Persegi Panjang  : "+ hitungLuas(panjang, lebar));


        //cara ke 2 tanpa parameter 
        System.out.println("Masukan Panjang (cm)  : ");
        pj = sc.nextInt();
        System.out.println("Masukan Lebar (cm) : ");
        lb = sc.nextInt();
        System.out.println();
        System.out.println("luas Persegi Panjang  : "+ hitungLuas());

        


     
    }
    // tipe data pada parameter harus sama dengan tipe data pada fungsi 
    // rumus = panjang * lebar
    static int hitungLuas (int p,int  l){ // buat fungsi harus di sini (yang di dalam buka tutup kurung ini nama nya parameter )
    int luas = p * l;  // hasil dari rumus akan di hitung sesuai angka dari usser
        return luas; // jadi hasil luas akan terus di kembalikan 


}
    //over loading fungsi : pembuatan fungsi dengan nama yang sama namun dengan 
    // jumlah parameter yang berbeda

    //fungsi hitunh luas tanpa parameter

    static int hitungLuas (){
        // variabel global >> clas level 
        int luas = pj * lb;
        return luas;

        
    }
    
    
}
