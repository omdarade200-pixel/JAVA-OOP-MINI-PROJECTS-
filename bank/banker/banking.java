package banker;


public class banking {
    


     static double getSI(double principle,double rate,double period){
        return (principle*rate*period)/100;
     }
     static double getCI(double principle,double rate,double period){
        double result= principle*Math.pow((1+rate/100),period);
        return result-principle;
     }


}
