package DesignPattern.Creational;


class Computer{
    // Mandatory
    private final String cpu;
    private final String ram;

    //Optional

    private final String storage;
    private final String gpu;

    Computer(Builder builder){
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
    }

    public static class Builder{
        // Mandatory
        private final String cpu;
        private final String ram;

        //Optional

        private String storage;
        private String gpu;

        Builder(String cpu,String ram){
            this.cpu = cpu;
            this.ram = ram;
        }

        Builder withStorage(String storage){
            this.storage = storage;
            return this;
        }
        Builder withGPU(String gpu){
            this.gpu = gpu;
            return this;
        }

        Computer build(){
            return new Computer(this);
        }

    }


}

public class BuilderPattern {
    public static void main(String[] args) {
        Computer computer = new Computer.Builder("Intel","3db").build();
    }
}
