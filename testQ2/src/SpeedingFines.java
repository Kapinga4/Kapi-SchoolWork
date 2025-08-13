public abstract class SpeedingFines extends Fine{
    public SpeedingFines(String citizenName, int speed, int finePayable) {
        super(citizenName, speed, finePayable);
    }
    @Override
    public String getCizitenName(){
        return"";
    }
    @Override
    public void PrintFine() {
        System.out.println("enter the person name" + getCitizenName());
        System.out.println("enter the speed" + getSpeed());
        System.out.println("Fine payable" + getFinePayable());
    }
}
