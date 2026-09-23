package Hospitalp;

public class inhousepaitent extends paitent {
    private double dicount=0.1;

    public inhousepaitent(int id,int days,int bedtype){
        super(id,days,bedtype);
        
    }

   

    public double getDicount() {
        return dicount;
    }
    public void setDicount(double dicount) {
        this.dicount = dicount;
    }

    public double getbill(){
        double totalbill=super.getbill();
        return  totalbill-(dicount*totalbill);
        
    }
}
