abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated;

    EnergySource(int sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    abstract double calculateEfficiency();

    void displayDetails() {
        System.out.println("Source ID: " + sourceId);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.println("Efficiency: " + String.format("%.2f", calculateEfficiency()) + "%");
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class EnergyDispatchDemo {
    public static void main(String[] args) {
        EnergySource source;

        System.out.println("Solar Energy Details:");
        source = new SolarEnergy(1, "Rooftop Solar Plant", 3750);
        source.displayDetails();

        System.out.println("\nWind Energy Details:");
        source = new WindEnergy(2, "Coastal Wind Farm", 6000);
        source.displayDetails();
    }
}
