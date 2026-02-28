package week_1_assessment.task3;

public class Main {
    public static void main(String[] args) {
      
        MobilePhone phone = new MobilePhone(50);
        phone.chargeBattery(30);
        phone.useBattery(20);
        phone.displayBatteryLevel();
    }
}
