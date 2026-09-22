package banker;

public class testbank {
    
    public static void main(String[] args) {
        double si = banking.getSI(10000, 6, 5);
        double ci = banking.getCI(10000, 6, 5);

        System.out.println("---------Intrest rate record---------");
        System.out.println("Simple Intrest        :  "+si);
        System.out.println("Compound Intrest      :  "+ci);
    }
}
