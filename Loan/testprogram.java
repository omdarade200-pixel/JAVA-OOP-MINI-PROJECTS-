package Loan;

public class testprogram {
    public static void main(String[] args) {
        bankloan[] loans= new bankloan[8];
        loans[0]=new personalloan(400000, 4);
        loans[1]=new personalloan(650000, 6);
        loans[2]=new personalloan(50000, 3);
        loans[3]=new personalloan(250000, 7);
        loans[4]=new homeloan(300000, 4);
        loans[5]=new homeloan(600000, 5);
        loans[6]=new homeloan(1600000, 4);
        loans[7]=new homeloan(2500000, 10);
    

        double totalemi=0;
        double totaltax=0;
        double totaldiscount=0;

        System.out.println("------------Loan Details-------------");

        for( bankloan loan : loans){
            double emi=loan.getemi();
            totalemi=totalemi+emi;

            System.out.println("Principal        : "+loan.getPrinciple());
            System.out.println("Period           : "+loan.getPeriod());
            System.out.println("Rate             : "+loan.getrate());
            System.out.println("EMI              : "+emi);

            if(loan instanceof personalloan){
                personalloan p= (personalloan) loan;
                double tax= p.gettax();
                totaltax= totaltax+tax;
                System.out.println("TAX              : "+tax);
            }

            if(loan instanceof homeloan){
                homeloan h=(homeloan) loan;
                double disc=h.discount();
                totaldiscount=totaldiscount+disc;
                System.out.println("Discount         : "+disc);


            }
            System.out.println("------------------------------------------------");

        }
        System.out.println("----------------Loan Records---------------");
        System.out.println("Total EMI                   : "+totalemi);
        System.out.println("Total Tax on Personal Loan  : "+totaltax);
        System.out.println("Total Discount on Home Loan : "+totaldiscount);
        System.out.println("");
    }
}
