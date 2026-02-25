public class BoardingPass {
    private String seatNumber;
    private String gate;
    
    @Override
    public String toString(){
        return "Seat Number: " + seatNumber + "\nGate: " + gate;
    }

    public BoardingPass(String seatNumber, String gate) {
        this.seatNumber = seatNumber;
        this.gate = gate;
    }
}
