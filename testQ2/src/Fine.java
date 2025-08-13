public abstract class Fine implements iFines {
    public String citizenName;
    public int speed;
    public int finePayable;

    public Fine(String citizenName,int speed,int finePayable){
        this.citizenName=citizenName;
        this.speed=speed;
        this.finePayable=finePayable;
    }

    public String getCitizenName() {
        return citizenName;
    }

    public int getSpeed() {
        return speed;
    }

    public int getFinePayable() {
        return finePayable;
    }

    public void setCitizenName(String citizenName) {
        this.citizenName = citizenName;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setFinePayable(int finePayable) {
        this.finePayable = finePayable;
    }
    public String payable(){
        if (speed>=120){
            System.out.println("speed is"+speed);
        }else{

        }
        return "";
    };

    public abstract String getCizitenName();

    public abstract void PrintFine();
}
