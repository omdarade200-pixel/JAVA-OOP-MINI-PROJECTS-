package Loan;

public class personalloan extends bankloan implements taxable {
    public personalloan(double principle,double period){
        super(principle, period);
    }

    public double getrate(){
        if(getPrinciple()<=500000){
            return 15f;
        }
        else {
            return 16f;
        }
    }

    public double gettax (){
        return 0.10*getemi();
    }
}
