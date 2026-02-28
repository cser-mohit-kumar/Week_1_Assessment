package week_1_assessment.task4;

public class Machine {

    private static int totalMachines = 0;
    private int machineId;
    private String machineType;
    
    static {
        System.out.println("Factory Monitoring System Started");
    }

    {
        System.out.println("Machine Object Created");
    }

    public Machine(int machineId, String machineType) {
        this.machineId = machineId;
        this.machineType = machineType;
        totalMachines++;
    }

    public void displayDetails() {
        System.out.println(machineId + " " + machineType);
    }

    public static int getTotalMachines() {
        return totalMachines;
    }
}