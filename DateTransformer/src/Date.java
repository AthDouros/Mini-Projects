public class Date {
    private int day , month , year;

    public int getday(){
            return day;
    }

    public int getmonth(){
        return month;
    }

    public int getyear(){
        return year;
    }

    public boolean setDate(int day, int month, int year){

        if(day>0 && day<=31){
            if(day>=29 && month == 11){
                return false;
            }else if(day == 31 && month % 2 != 1){
                return false;
            }else{
                this.day=day;
                if(month>0 && month <12){
                    this.month=month;
                    if(year>1582 && year < 2024){
                        this.year=year;
                        return true;
                    }else{
                        return false;
                    }
                }else{
                    return false;
                }
            }
        }else{
            return false;
        }
    }

    public void print(){
        if(day<10){
            System.out.println("0"+day+"/"+month+"/"+year);
        }else{
            System.out.println(day+"/"+month+"/"+year);
        }
    }

    public void Fullprint(){
        if (getmonth() == 1) {
            System.out.println(day + " January " + year);
        } else if (getmonth() == 2) {
            System.out.println(day + " February " + year);
        } else if (getmonth() == 3) {
            System.out.println(day + " March " + year);
        } else if (getmonth() == 4) {
            System.out.println(day + " April " + year);
        } else if (getmonth() == 5) {
            System.out.println(day + " May " + year);
        } else if (getmonth() == 6) {
            System.out.println(day + " June " + year);
        } else if (getmonth() == 7) {
            System.out.println(day + " July " + year);
        } else if (getmonth() == 8) {
            System.out.println(day + " August " + year);
        } else if (getmonth() == 9) {
            System.out.println(day + " September " + year);
        } else if (getmonth() == 10) {
            System.out.println(day + " October " + year);
        } else if (getmonth() == 11) {
            System.out.println(day + " November " + year);
        } else if (getmonth() == 12) {
            System.out.println(day + " December " + year);
        }
    }
}
