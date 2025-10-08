import java.io.Serializable;

public class Train implements Serializable {
    private int trainNo;
    private String source;
    private String destination;
    private double fare;
    private int seats;

    public Train(int trainNo, String source, String destination, double fare, int seats) {
        this.trainNo = trainNo;
        this.source = source;
        this.destination = destination;
        this.fare = fare;
        this.seats = seats;
    }

    public int getTrainNo() { return trainNo; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public double getFare() { return fare; }
    public int getSeats() { return seats; }

    public void setSeats(int seats) { this.seats = seats; }

    @Override
    public String toString() {
        return "Train{" +
                "TrainNo=" + trainNo +
                ", From='" + source + '\'' +
                ", To='" + destination + '\'' +
                ", Fare=" + fare +
                ", AvailableSeats=" + seats +
                '}';
    }
}
