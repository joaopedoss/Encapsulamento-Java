package washmachine;

public class Info {
    private double waterlvl;
    private double shampoolvl;
    private boolean pet;
    private boolean machine;

    public Info() {}

    public Info(double waterlvl, double shampoolvl, boolean pet, boolean machine) {
        this.waterlvl = waterlvl;
        this.shampoolvl = shampoolvl;
        this.pet = pet;
        this.machine = machine;
    }

    public double getWaterlvl() {
        return waterlvl;
    }

    public void setWaterlvl(double waterlvl) {
        this.waterlvl = waterlvl;
    }

    public double getShampoolvl() {
        return shampoolvl;
    }

    public void setShampoolvl(double shampoolvl) {
        this.shampoolvl = shampoolvl;
    }

    public boolean isPet() {
        return pet;
    }

    public void setPet(boolean pet) {
        this.pet = pet;
    }

    public boolean isMachine() {
        return machine;
    }

    public void setMachine(boolean machine) {
        this.machine = machine;
    }

    // ---- MÉTODOS ----

    public String bath() {
        if (!pet && waterlvl > 9 && shampoolvl > 1 && machine) {
            pet = true;
            waterlvl -= 10;
            shampoolvl -= 2;
            machine = false;
            return "Seu pet tomou banho!";
        }
        return "A máquina está ocupada ou sem recursos.";
    }

    public double rewater() {
        return waterlvl += 2;
    }

    public double reshampoo() {
        return shampoolvl += 2;
    }

    public String quatwater() {
        return "Volume de água: " + waterlvl;
    }

    public String quatshampoo() {
        return "Volume de shampoo: " + shampoolvl;
    }

    public String busypet() {
        return pet ? "O pet está no banho." : "O banho está livre.";
    }

    public String petonmachine() {
        if (pet)
            return "O pet já está no banho.";

        pet = true;
        return "O pet entrou no banho.";
    }

    public String removepet() {
        if (!pet)
            return "Não há pet no banho.";

        pet = false;
        return "O pet saiu do banho.";
    }

    public String cleanmachine() {
        if (machine)
            return "A máquina já está limpa.";

        machine = true;
        return "A máquina foi limpa.";
    }
}
