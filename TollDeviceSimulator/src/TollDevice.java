public class TollDevice {
    final String rec;
    double balance;

    public TollDevice(String r , int b){
        rec = r;
        this.balance += b;
    }

    public void addMoney(double am){
        this.balance += am;
    }

    public boolean TollPass(double entry){
        if(this.balance < entry){
            return false;
        }else{
            this.balance -= entry;
            return true;
        }
    }

    public double getBalance(){
        return balance;
    }

}
