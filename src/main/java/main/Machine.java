package main;

public class Machine {
    private String type;
    private String model;
    private Worker operator;

    public Machine(String model, String type, Worker operator) {
        this.model = model;
        this.type = type;
        this.operator = operator;
    }

    public String getMachineDetails() {
        return "Koneen tiedot: " + type + ", " + model + "\n" + "Työntekijän tiedot: " + operator.getWorkerName() + ", " + operator.getWorkerRole() + "\n";
    }

}
