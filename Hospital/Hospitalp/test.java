package Hospitalp;

public class test {
    public static void main(String[] args) {
        
        paitent p = new paitent(101,5,3);
        System.out.println("------------------------------------------------");
        System.out.println("---------Hospital paitent record---------");
        System.out.println("paitent id                 :   "+p.getid());
        System.out.println("days paitent stay          :   "+p.getdays());
        System.out.println("paitent bed type           :   "+p.getbedtype());
        System.out.println("Total bill with discount   :   "+p.getbill());
        System.out.println("-------------------------------------------------");

        inhousepaitent p1 = new inhousepaitent(102, 11, 1);
        System.out.println("------------------------------------------------");
        System.out.println("------In house paitent record---------");
        System.out.println("paitent id                 :   "+p1.getid());
        System.out.println("days paitent stay          :   "+p1.getdays());
        System.out.println("paitent bed type           :   "+p1.getbedtype());
        System.out.println("Total bill with discount   :   "+p1.getbill());
        System.out.println("-------------------------------------------------");


    }
}
