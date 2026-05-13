import java.util.Scanner;
public class latianFungsiNilai {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = 0;
        int [] nilai;

        System.out.print("Masukkan jumlah nilai: ");
        n = sc.nextInt();
        nilai = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + " = ");
            nilai[i] = sc.nextInt();
        }
        
        System.out.println("Nilai tertinggi adalah: " + getNilaiMax(nilai));
        sc.close();
    }

    static int getNilaiMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
}







