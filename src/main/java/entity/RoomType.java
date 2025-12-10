package entity;

public class RoomType extends Room {
    protected String deluxeRoom;
    protected String doubleDeluxeRoom;
    protected String singleRoom;
    protected String doubleRoom;

    public RoomType(int roomNumber, String roomType) {
        super(roomNumber,roomType);
    }


    @Override
    public void checkout() {
            System.out.println("(Luxury Tax of $50 for Deluxe or $75 DoubleDeluxe added to bill)");
        }
    }

