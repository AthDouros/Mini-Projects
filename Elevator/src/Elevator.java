public class Elevator {
    private final int minLvl , maxLvl;
    private int curLvl;

    public Elevator(int MinL , int MaxL){
        this.minLvl = MinL;
        this.maxLvl = MaxL;
        this.curLvl = MinL;
    }

    public Elevator(int MaxL){
        this.minLvl = 0;
        this.maxLvl = MaxL;
        this.curLvl = 0;
    }

    public int getCurrentLevel(){
        return this.curLvl;
    }

    public boolean CallFrom(int Level){
        System.out.println("The Elevator is called from level :" + Level);
            if(this.curLvl == Level){
                System.out.println("The elevator level is the same as the level you called it from. No movement needed.");
                return true;
            }else if(Level > maxLvl || Level < minLvl){
                System.out.println("OUT OF BOUNDS. There will be mo action or movement");
                return false;
            }else{
                movement(Level);
                System.out.println("The elevator has arrived at level : " + curLvl);
                return true;
            }
    }

    public boolean GoTo(int Level){
            if(this.curLvl == Level){
                System.out.println("The elevator level is the same as the level you want to go. No movement needed.");
                return false;
            }else if(Level > maxLvl || Level < minLvl){
                System.out.println("OUT OF BOUNDS. There will be mo action or movement");
                return false;
            }else{
                movement(Level);
                System.out.println("The elevator has arrived at level : " + curLvl);
                return true;
            }
    }

    private void movement(int l){
        if (curLvl > l){
            System.out.println("Going down...");
            do{
                System.out.println("Now at level " + curLvl);
                curLvl--;
            }while(this.curLvl!=l);
        }else{
            System.out.println("Going up...");
            do{
                System.out.println("Now at level " + curLvl);
                curLvl++;
            }while(this.curLvl!=l);
        }
    }

}
