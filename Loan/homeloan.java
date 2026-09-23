package Loan;

public class homeloan extends bankloan implements discountable{
    public homeloan(double principle,double period){
        super(principle,period);
    }

        public double getrate(){
            if(getPrinciple()<=2000000){
                return 10f;
            }
            else {
                return 11f;
            }
        }

        public double discount(){
            return 0.5*getemi();
        }

    
        
    }

