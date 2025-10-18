
interface Builder {
    void setCarType(CarType type);
    void setSeats(int seats);
    void setEngine(Engine engine);
    void setTransmission(Transmission transm);
    void setTripComputer(TripComputer tripComp);
    void setGPSNavigator(GPSNavigator gpsNavig);
}

class CarBuilder implements Builder{
    private CarType type;
    private int seats;
    private Engine engine;
    private Transmission transm;
    private TripComputer tripComp;
    private GPSNavigator gpsNavig;

    @Override
    public void setCarType(CarType type){
        this.type = type;
    }

    @Override
    public void setSeats(int seats){
        this.seats = seats;
    }

    @Override
    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    @Override
    public void setTransmission(Transmission transm){
        this.transm = transm;
    }
    @Override
    public void setTripComputer(TripComputer tripComp){
        this.tripComp = tripComp;
    }
    @Override
    public void setGPSNavigator(GPSNavigator gpsNavig){
        this.gpsNavig = gpsNavig;
    }

    public Car getResultCar() {
        return new Car(type, seats, engine, transm, tripComp, gpsNavig);
    }
}

class ManualBuilder implements Builder{
    private CarType type;
    private int seats;
    private Engine engine;
    private Transmission transm;
    private TripComputer tripComp;
    private GPSNavigator gpsNavig;

    @Override
    public void setCarType(CarType type){
        this.type = type;
    }

    @Override
    public void setSeats(int seats){
        this.seats = seats;
    }

    @Override
    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    @Override
    public void setTransmission(Transmission transm){
        this.transm = transm;
    }
    @Override
    public void setTripComputer(TripComputer tripComp){
        this.tripComp = tripComp;
    }
    @Override
    public void setGPSNavigator(GPSNavigator gpsNavig){
        this.gpsNavig = gpsNavig;
    }

    public Manual getResultManual() {
        return new Manual(type, seats, engine, transm, tripComp, gpsNavig);
    }
}

class Car {
    private final CarType carType;
    private final int seats;
    private final Engine engine;
    private final Transmission transm;
    private final TripComputer tripComp;
    private final  GPSNavigator gpsNavig;
    private double fuel = 0;


    public Car(CarType type, int seats, Engine engine, Transmission transm, TripComputer tripComp, GPSNavigator gpsNavig) {
        this.carType = type;
        this.seats = seats;
        this.engine = engine;
        this.transm = transm;
        this.tripComp = tripComp;
        if (this.tripComp != null){
            this.tripComp.setCar(this);
        }

        this.gpsNavig = gpsNavig;
    }


    public CarType getCarType(){
        return this.carType;
    }

    public double getFuel() {
        return this.fuel;
    }

    public void setFuel(double fuel) {
        this.fuel = fuel;
    }

    public Engine getEngine(){
        return this.engine;
    }

    public Transmission getTransmission(){
        return this.transm;
    }

    public TripComputer getTripComputer(){
        return this.tripComp;
    }

    public GPSNavigator getGpsNavigator(){
        return this.gpsNavig;
    }
}

class Manual {
    private final CarType carType;
    private final int seats;
    private final Engine engine;
    private final Transmission transm;
    private final TripComputer tripComp;
    private final  GPSNavigator gpsNavig;

    public Manual(CarType type, int seats, Engine engine, Transmission transm, TripComputer tripComp, GPSNavigator gpsNavig) {
        this.carType = type;
        this.seats = seats;
        this.engine = engine;
        this.transm = transm;
        this.tripComp = tripComp;
        this.gpsNavig = gpsNavig;
    }

    public String prinInformation(){
        String info = "";
        info += "Typ of car: " + carType + "\n";
        info += "Count of seats: " + seats + "\n";
        info += "Engine: type - " + engine.getType() + "; volume - " + engine.getVolume() +"; mileage - " + engine.getMileage() + "\n";
        info += "Transmission: " + transm + "\n";
        if (this.tripComp != null) {
            info += "Trim Computer: " + tripComp.getFunctional() + "\n"; 
        } else {
            info += "Trim Computer: NOT FOUND \n";
        }

        if (this.gpsNavig != null) {
            info += "GPS Navigator: " + gpsNavig.GetFunctional() + "\n";
        } else {
            info += "GPS Navigator: NOT FOUND \n";
        }
        return info;
    }
}

enum CarType {
    CITY_CAR, SPORTS_CAR, SUV, ROADSTER, MINIVAN, PICKUP
}

enum TypeEngine {
    DIESEL, GASOLINE, ELECTRIC
}

class Engine {
    private final TypeEngine typeEng;
    private final double volume;
    private double mileage;
    private boolean started;

    public Engine(TypeEngine typeEng, double volume, double mileage) {
        this.typeEng = typeEng;
        this.volume = volume;
        this.mileage = mileage;
    }

    public void on() {
        started = true;
    }

    public void off() {
        started = false;
    }

    public boolean isStarted() {
        return started;
    }

    public void go(double mileage) {
        if (started) {
            this.mileage += mileage;
        } else {
            System.err.println("Cannot go(), you must start engine first!");
        }
    }

    public double  getMileage() {
        return this.mileage;
    }

    public TypeEngine getType() {
        return this.typeEng;
    }

    public double  getVolume() {
        return this.volume;
    }
}

enum Transmission {
    SINGLE_SPEED, MANUAL, AUTOMATIC, SEMI_AUTOMATIC
}

class TripComputer {
    private Car car;

    public void setCar(Car car) {
        this.car = car;
    }

    public void showFuelLevel() {
        System.out.println("Fuel level: " + car.getFuel());
    }

    public void showStatus() {
        if (this.car.getEngine().isStarted()) {
            System.out.println("Car is started");
        } else {
            System.out.println("Car isn't started");
        }
    }

    public String getFunctional() {
        return "Functional";
    }
}

class GPSNavigator {
    private String route;
    
    public GPSNavigator() {
        this.route = "NOT ROUTE";
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public String getRoute() {
        return route;
    }

    public String GetFunctional() {
        return "Functional";
    }
}

class Director {
    public void constructSportsCar(Builder builder) {
        builder.setCarType(CarType.SPORTS_CAR);
        builder.setSeats(2);
        builder.setEngine(new Engine(TypeEngine.GASOLINE,3.0, 0));
        builder.setTransmission(Transmission.SEMI_AUTOMATIC);
        builder.setTripComputer(new TripComputer());
        builder.setGPSNavigator(new GPSNavigator());
    }

    public void constructCityCar(Builder builder) {
        builder.setCarType(CarType.CITY_CAR);
        builder.setSeats(2);
        builder.setEngine(new Engine(TypeEngine.ELECTRIC,0, 0));
        builder.setTransmission(Transmission.AUTOMATIC);
        builder.setTripComputer(new TripComputer());
        builder.setGPSNavigator(new GPSNavigator());
    }

    public void constructSUV(Builder builder) {
        builder.setCarType(CarType.SUV);
        builder.setSeats(4);
        builder.setEngine(new Engine(TypeEngine.DIESEL,2.5, 0));
        builder.setTransmission(Transmission.MANUAL);
        builder.setGPSNavigator(new GPSNavigator());
    }

    public void constructRoadster(Builder builder) {
        builder.setCarType(CarType.ROADSTER);
        builder.setSeats(2);
        builder.setEngine(new Engine(TypeEngine.ELECTRIC,0, 0));
        builder.setTransmission(Transmission.AUTOMATIC);
        builder.setTripComputer(new TripComputer());
        builder.setGPSNavigator(new GPSNavigator());
    }

    public void constructMinivan(Builder builder) {
        builder.setCarType(CarType.MINIVAN);
        builder.setSeats(6);
        builder.setEngine(new Engine(TypeEngine.GASOLINE,3.2, 0));
        builder.setTransmission(Transmission.AUTOMATIC);
        builder.setTripComputer(new TripComputer());
        builder.setGPSNavigator(new GPSNavigator());
    }

    public void constructPickup(Builder builder) {
        builder.setCarType(CarType.PICKUP);
        builder.setSeats(2);
        builder.setEngine(new Engine(TypeEngine.DIESEL,5.4, 0));
        builder.setTransmission(Transmission.MANUAL);
        builder.setGPSNavigator(new GPSNavigator());
    }


}

public class BuilderExample {
    public static void main(String[] args) {
        Director director = new Director();


        CarBuilder builder = new CarBuilder();
        director.constructSportsCar(builder);

        Car car = builder.getResultCar();
        System.err.println("Car build: " + car.getCarType());

        ManualBuilder manualbld = new ManualBuilder();

        director.constructSportsCar(manualbld);
        Manual carman = manualbld.getResultManual();
        System.out.println("Car manual build: " + carman.prinInformation());

    }
}