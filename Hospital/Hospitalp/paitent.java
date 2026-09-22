package Hospitalp;
 public class paitent {

    
    
    private int id;
    private int days;
    private int bedtype;

    public paitent(){

    }

    public paitent (int id,int days, int bedtype){
        this.id=id;
        this.days=days;
        this.bedtype=bedtype;
    }
    

    public int getid(){
        return id;

    }
    public void setid(int value){
        id=value;
    }
    public int getdays(){
        return days;
    }
    public void setdays(int value){
        days=value;
    }
    public int getbedtype(){
        return bedtype;

    }
    public void setbedtype(int value){
        bedtype=value;
    }

    public double getpriceperday(){
        if(bedtype == 1){
            return 500;
        }
        else if(bedtype == 2){
            return 350;
        }
        else if(bedtype==3){
            return 200;
        }
        else {
            return 250;
        }


    }

    public double getbill(){
        return days*getpriceperday();
    }


}
