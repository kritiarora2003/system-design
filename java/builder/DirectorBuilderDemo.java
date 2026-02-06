// director is basically just a class
// which does the builder work for you
// like .add-age().add-phone().build() 
// these things it will do for you

public class DirectorBuilderDemo {

    public static void main(String[] args) {

        // Build a gaming computer
        ComputerBuilder gamingBuilder = new GamingComputerBuilder();
        ComputerDirector director = new ComputerDirector(gamingBuilder);

        Computer gamingPC = director.construct();
        gamingPC.show();

        // You could swap builder easily
        ComputerBuilder officeBuilder = new OfficeComputerBuilder();
        ComputerDirector director2 = new ComputerDirector(officeBuilder);

        Computer officePC = director2.construct();
        officePC.show();
    }
}

/* ========== PRODUCT ========== */

class Computer {
    String cpu;
    String ram;
    String storage;

    void show() {
        System.out.println(cpu + " | " + ram + " | " + storage);
    }
}

/* ========== BUILDER INTERFACE ========== */

interface ComputerBuilder {
    void buildCPU();
    void buildRAM();
    void buildStorage();
    Computer getComputer();
}

/* ========== CONCRETE BUILDERS ========== */

class GamingComputerBuilder implements ComputerBuilder {

    private Computer computer = new Computer();

    public void buildCPU() {
        computer.cpu = "High-end CPU";
    }

    public void buildRAM() {
        computer.ram = "32GB RAM";
    }

    public void buildStorage() {
        computer.storage = "1TB SSD";
    }

    public Computer getComputer() {
        return computer;
    }
}

class OfficeComputerBuilder implements ComputerBuilder {

    private Computer computer = new Computer();

    public void buildCPU() {
        computer.cpu = "Mid-range CPU";
    }

    public void buildRAM() {
        computer.ram = "16GB RAM";
    }

    public void buildStorage() {
        computer.storage = "512GB SSD";
    }

    public Computer getComputer() {
        return computer;
    }
}

/* ========== DIRECTOR ========== */

class ComputerDirector {

    private ComputerBuilder builder;

    ComputerDirector(ComputerBuilder builder) {
        this.builder = builder;
    }

    public Computer construct() {
        builder.buildCPU();
        builder.buildRAM();
        builder.buildStorage();
        return builder.getComputer();
    }
}
