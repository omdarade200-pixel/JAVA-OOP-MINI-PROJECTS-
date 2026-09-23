package Loan;

public abstract class bankloan {
    
    private double principle;
    private double period;

    public bankloan(){
        this.principle=0;
        this.period=0;

    }

    public bankloan(double principle,double period){
        this.principle=principle;
        this.period=period;
    }

    public double getPrinciple() {
        return principle;
    }

    public void setPrinciple(double principle) {
        this.principle = principle;
    }
    public double getPeriod() {
        return period;
    }
    public void setPeriod(double period) {
        this.period = period;
    }

    public abstract double getrate();

    public double getemi(){
        double p=principle;
        double r=getrate();
        double n=period;

        return p*(1+r*n/100)/(12*n);
    }
}
