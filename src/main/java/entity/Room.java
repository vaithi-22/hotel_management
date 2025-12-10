package entity;

public class Room extends Guest {
    protected int roomNumber;
    public boolean isBooked;
    public double foodBill;
    public String roomType;


    public Room(int roomNumber, String roomType) {
        this.roomNumber = roomNumber;
        this.foodBill = 0;
        this.isBooked = false;
        this.roomType = roomType;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public void bookRoom(String name, String contact, String email) {
        this.guestName = name;
        this.contactNumber = contact;
        this.email=email;
        this.isBooked = true;
        System.out.println("Room " + roomNumber + " booked successfully for " + guestName + "!");
    }

    public void orderFood(double amount) {
        this.foodBill += amount;
    }

    public void checkout() {
        this.guestName = null;
        this.contactNumber = null;
        this.email=null;
        this.isBooked = false;
        this.foodBill = 0;
    }
}

