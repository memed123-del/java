import java.util.Scanner;

public class VolumeTabung {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jari-jari dan tinggi: ");
        double r = input.nextDouble();
        double t = input.nextDouble();
        
        double volume = Math.PI * r * r * t;
        System.out.println("Volume Tabung: " + volume);
    }
}
