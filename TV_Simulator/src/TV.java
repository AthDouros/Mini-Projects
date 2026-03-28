public class TV {
    private boolean chk = false;
    private int vlm = 0 , ch = 0;

    public boolean isOn(){
        return chk;
    }

    public int getChannel(){
        return ch;
    }

    public int getVolume(){
        return vlm;
    }

    public boolean ChannelChange(int nc){
        if (chk == true){
            if (nc > 0 && nc <=100){
                ch = nc; 
                return true;
            }
            else{
                return false;
            }
        }else{
            return false;
        }
    }

    public boolean ChannelChangeUp(){
        if (chk == true){
            if (ch < 100){
                ch++; 
                return true;
            }else if(ch == 100){
                ch = 0;
                return true;
            }
            else{
                return false;
                //System.out.println("Error this channel does not exist");
            }
        }else{
            return false;
            //System.out.println("The TV is not On");
        }
    }

    public boolean ChangeChannelDown(){
        if (chk == true){
            if (ch > 0){
                ch--; 
                return true;
            }else if(ch == 0){
                ch = 100;
                return true;
            }
            else{
                return false;
                //System.out.println("Error this channel does not exist");
            }
        }else{
            return false;
            //System.out.println("The TV is not On");
        }
    }

    public boolean ChangeVolumeUp(){
        if (chk == true){
            if (vlm < 100){
                vlm++; 
                return true;
            }
            else{
                return false;
                //System.out.println("Error this channel does not exist");
            }
        }else{
            return false;
            //System.out.println("The TV is not On");
        }
    }

    public boolean ChangeVolumeDown(){
        if (chk == true){
            if (vlm > 0){
                vlm--; 
                return true;
            }
            else{
                return false;
                //System.out.println("Error this channel does not exist");
            }
        }else{
            return false;
            //System.out.println("The TV is not On");
        }
    }

    public void ChangeStatus(){
        if (chk == false){
            chk = true;
        }else{
            chk = false;
        }
    }

    }


