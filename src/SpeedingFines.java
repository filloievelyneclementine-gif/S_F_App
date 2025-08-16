// interface
interface Fine {
    void printFine();
}

// abstract class
abstract class Speed {
    protected String citizenName;
    protected double speed;
    protected double finePayable;

    public Speed(String citizenName, double speed) {
        this.citizenName = citizenName;
        this.speed = speed;
    }

    public void calculateFine() {
        if (speed > 120) {
            finePayable = speed * 10.20;
        } else {
            finePayable = 0;
        }
    }
}

// class extending abstract and implementing interface
public class SpeedingFines extends Speed implements Fine {

    public SpeedingFines(String citizenName, double speed) {
        super(citizenName, speed);
    }

    @Override
    public void printFine() {
        System.out.println("********************************");
        System.out.println("PERSON: " + citizenName);
        System.out.println("SPEED: " + speed);
        System.out.println("FINE PAYABLE: R " + finePayable);
        System.out.println("********************************");
    }
}
