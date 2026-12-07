public class Neighbor {
    private double distance;
    private String label;

    public Neighbor(double distance, String label){
        this.distance = distance;
        this.label = label;
    }

    public double getDistance() {
        return distance;
    }

    public String getLabel() {
        return label;
    }
}
