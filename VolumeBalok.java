import java.util.Scanner;

public class VolumeBalok {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan panjang, lebar, tinggi: ");
        double p = input.nextDouble();
        double l = input.nextDouble();
        double t = input.nextDouble();
        
        double volume = p * l * t;
        System.out.println("Volume Balok: " + volume);
    }
}
