import java.util.ArrayList;

public class Phonebook {
    private ArrayList<PhonebookRecord> info = new ArrayList<>();
    

    public void add(String name , String phone){
        info.add(new PhonebookRecord(name, phone));
    }

    public String findOnePhone(String name){
        for(PhonebookRecord element : info){
            if(element.getName().equalsIgnoreCase(name)){
                return element.getPhone();
            }
        }
        return "Not Found";
    }

    public ArrayList<String> findAllPhones(String name){
        boolean check = false;
        ArrayList<String> search = new ArrayList<>();
        for(PhonebookRecord element : info){
            if(element.getName().equalsIgnoreCase(name)){
                search.add(element.getPhone());
                check = true;
            }
        }
        if(check){
           return search; 
        }else{
            search.add("Not Found");
            return search;
        }
        
    }

    public void SortRecords(){
        PhonebookRecord temp;
        for(int i=0;i<info.size();i++){
            for(int j=0;j<info.size()-1;j++){
                if(info.get(j).getName().compareToIgnoreCase(info.get(j+1).getName()) < 0){
                   temp = info.get(j);
                   info.set(j, info.get(j + 1));
                   info.set(j + 1, temp);
                }
            }
        }
    }

    public void printRecords(){
        for(PhonebookRecord element : info){
            System.out.println(element);
        }
    }
}
