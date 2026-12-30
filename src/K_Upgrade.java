import java.util.Scanner;

public class K_Upgrade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan Operasi : ");
        String operasi = input.nextLine();

        System.out.println("Masukkan Angka1 : ");
        int angka1 = input.nextInt();
        System.out.println("Masukkan Angka2 : ");
        int angka2 = input.nextInt();
        int hasil;

        switch (operasi) {
            case "+":
                hasil = angka1 + angka2;
                System.out.println("Penjumlahan : " + hasil);
                break;

            case "-":
                hasil = angka1 - angka2;
                System.out.println("Pengurangan : " + hasil);
                break;

            case "/":
                if (angka2 == 0) {
                    System.out.println("Ndak Bisa");
                } else {
                    hasil = angka1 / angka2;
                    System.out.println("Pembagian : " + (double) hasil);
                }
                break;

            case "*":
                hasil = angka1 * angka2;
                System.out.println("Perkalian : " + hasil);
                break;

            case "%":
                if (angka2 == 0) {
                    System.out.println("Ndak Bisa");
                } else {
                    hasil = angka1 % angka2;
                    System.out.println("Sisa Bagi : " + hasil);
                }
                break;

            default:
                System.out.println("Operasi Ngawur !");
                break;
        }
    }
}
