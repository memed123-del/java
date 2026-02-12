public class OperatorAssignment {
    public static void main(String[] args) {
        int data = 10; // = output 10
        System.out.println("=  output " + data);
        
        data += 10;    // += output 20
        System.out.println("+= output " + data);
        
        data -= 20;    // -= output 0
        System.out.println("-= output " + data);
        
        data = 10;     // reset ke 10 untuk operasi berikutnya
        data *= 10;    // *= output 100
        System.out.println("*= output " + data);
        
        data /= 100;   // /= output 1
        System.out.println("/= output " + data);
        
        data %= 1;     // %= output 0
        System.out.println("%= output " + data);
    }
}
