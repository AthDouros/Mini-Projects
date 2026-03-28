public class PhonebookRecord {
    private String name , phone;

    public PhonebookRecord(String n , String p){
        this.name = n;
        this.phone = p;
    }

    public String getName(){
        return this.name;
    }

    public String getPhone(){
        return this.phone;
    }

    public void setName(String name){
         this.name = name;
    }

    public void setPhone(String phone){
       this.phone = phone;
    }

    public String toString(){
        return ("Name: " + this.name + " Phone: " + this.phone);
    }
}
