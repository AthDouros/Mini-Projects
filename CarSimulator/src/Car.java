class Car {
    private String name;
    private double cons; 
    private final double tank = 50.0;
    private double fuelLvl;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setCons(double cons) {
        this.cons = cons;
    }

    public double getCons() {
        return cons;
    }

    public double getFuelLevel() {
        return fuelLvl;
    }

    public void printFuel() {
        System.out.println("Litters in the deposit: " + fuelLvl);
    }

    public void fillUp() {
        double fuelNeeded = tank - fuelLvl;
        fuelLvl = tank;
        System.out.println("Filling ... :"+fuelNeeded+" litters were added");
    }

    public void fillUp(double liters) {
        double fuelAdded;
        if (fuelLvl + liters > tank) {
            fuelAdded = tank - fuelLvl;
            fuelLvl = tank;
        } else {
            fuelLvl += liters;
            fuelAdded = liters;
        }
        System.out.println(fuelAdded + " litters were added");
    }

    public void takeTrip(double distance) {
        double fuelNeeded = (distance * cons) / 100;
        
        if (fuelNeeded <= fuelLvl) {
            fuelLvl -= fuelNeeded;
            System.out.println("You traveled " + distance + " Kilometers. There are " + fuelLvl + " more litters");
            
            if (fuelLvl < tank * 0.10) {
                System.out.println("Warning! There is less than 10% of fuel left!");
            }
        } else {
            fuelLvl = 0;
            System.out.println("Not enough fuel for the rest of the trip");
        }
    }
}