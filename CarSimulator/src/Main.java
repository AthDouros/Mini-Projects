public class Main {
    public static void main(String[] args) throws Exception {
                Car myCar = new Car();
                myCar.setName("Mercedes");
                myCar.setCons(8.4); 
                
                myCar.fillUp();
                myCar.printFuel();
        
                myCar.takeTrip(120);
                myCar.printFuel();
        
                myCar.fillUp(5);
                myCar.printFuel();
        
                myCar.fillUp(20);
                myCar.printFuel();
        
                myCar.takeTrip(600);
                myCar.printFuel();
            }
        }
