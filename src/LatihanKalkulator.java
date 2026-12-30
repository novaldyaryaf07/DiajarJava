import java.util.Scanner;

public class LatihanKalkulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan Operasi : ");
        String operasi = input.nextLine();

        if (operasi.equals("+")) {
            System.out.print("Masukkan Angka ke-1: ");
            int angka1 = input.nextInt();

            System.out.print("Masukkan Angka ke-2: ");
            int angka2 = input.nextInt();

            System.out.println("Penjumlahan : " + (angka1 + angka2));
        } else if (operasi.equals("/")) {
            System.out.print("Masukkan Angka ke-1: ");
            int angka1 = input.nextInt();

            System.out.print("Masukkan Angka ke-2: ");
            int angka2 = input.nextInt();

            System.out.println("Pembagian : " + (double) angka1 / angka2);
        } else if (operasi.equals("-")) {
            System.out.print("Masukkan Angka ke-1: ");
            int angka1 = input.nextInt();

            System.out.print("Masukkan Angka ke-2: ");
            int angka2 = input.nextInt();

            System.out.println("Pengurangan : " + (angka1 - angka2));
        } else if (operasi.equals("*")) {
            System.out.print("Masukkan Angka ke-1: ");
            int angka1 = input.nextInt();

            System.out.print("Masukkan Angka ke-2: ");
            int angka2 = input.nextInt();

            System.out.println("Perkalian : " + (angka1 * angka2));
        } else if (operasi.equals("%")) {
            System.out.print("Masukkan Angka ke-1: ");
            int angka1 = input.nextInt();

            System.out.print("Masukkan Angka ke-2: ");
            int angka2 = input.nextInt();

            System.out.println("Sisa Bagi : " + (angka1 % angka2));
        } else {
            System.out.println("Operasi Ngawur !");
        }
    }
}
