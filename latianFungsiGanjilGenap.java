import java.util.Scanner;
public class latianFungsiGanjilGenap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int angka = 0;

        System.out.println("Masukan Angka : ");
        angka = sc.nextInt();
        System.out.println();

        System.out.println("Hasil jenis Angka : "+ isGanjil(angka));

    
        
    }
    static boolean isGanjil (int angka){
        if (angka % 2 == 1){ 
           System.out.println("Ganjil");
            return true;
        } else {
            System.out.println("Genap");
            return false;
        }
    
    }
}