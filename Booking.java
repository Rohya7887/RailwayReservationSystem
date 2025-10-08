import java.io.Serializable;

public class Booking implements Serializable {
    private int bookingId;
    private Passenger passenger;
    private Train train;

    public Booking(int bookingId, Passenger passenger, Train train) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.train = train;
    }

    public int getBookingId() { return bookingId; }
    public Passenger getPassenger() { return passenger; }
    public Train getTrain() { return train; }

    @Override
    public String toString() {
        return "Booking{" +
                "BookingID=" + bookingId +
                ", " + passenger +
                ", TrainNo=" + train.getTrainNo() +
                ", From=" + train.getSource() +
                ", To=" + train.getDestination() +
                ", Fare=" + train.getFare() +
                '}';
    }
}
