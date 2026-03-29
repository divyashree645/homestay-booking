package com.homestay;

public class RoomDetails implements RoomBillComponent {

    private int billId;
    private String customerName;
    private String typeOfRoom;
    private int noOfExtraPersons;
    private int noOfDaysOfStay;

    private static int counter = 101;

    // Getters
    public int getBillId() {
        return billId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getNoOfDaysOfStay() {
        return noOfDaysOfStay;
    }

    // Constructor
    public RoomDetails(String customerName, String typeOfRoom,
                       int noOfExtraPersons, int noOfDaysOfStay) {

        this.billId = counter++;
        this.customerName = customerName;
        this.typeOfRoom = typeOfRoom;
        this.noOfExtraPersons = noOfExtraPersons;
        this.noOfDaysOfStay = noOfDaysOfStay;
    }

    // Validate extra persons (0–2 allowed)
    public boolean validateNoOfExtraPerson() {
        if (noOfExtraPersons >= 0 && noOfExtraPersons <= 2) {
            return true;
        } else {
            System.out.println("Only 0 to 2 extra persons allowed!");
            return false;
        }
    }

    // Validate room type
    public boolean validateTypeOfRoom() {
        if (typeOfRoom.equalsIgnoreCase("Standard") ||
                typeOfRoom.equalsIgnoreCase("Deluxe") ||
                typeOfRoom.equalsIgnoreCase("Cottage")) {
            return true;
        } else {
            System.out.println("Invalid room type!");
            return false;
        }
    }

    // Validate days (1–15)
    public boolean validateNoOfDaysOfStay() {
        if (noOfDaysOfStay >= 1 && noOfDaysOfStay <= 15) {
            return true;
        } else {
            System.out.println("Stay must be between 1 and 15 days!");
            return false;
        }
    }

    @Override
    public float calculateBill() {

        // Step 1: validations
        if (!validateTypeOfRoom() ||
                !validateNoOfDaysOfStay() ||
                !validateNoOfExtraPerson()) {
            return -1;
        }

        // Step 2: find base fare
        int baseFare = 0;

        switch (typeOfRoom.toLowerCase()) {
            case "standard":
                baseFare = 2500;
                break;
            case "deluxe":
                baseFare = 3500;
                break;
            case "cottage":
                baseFare = 5500;
                break;
        }

        // Step 3: calculate bill
        double totalBill = (noOfDaysOfStay * baseFare)
                + (noOfDaysOfStay * FOOD_CHARGE)
                + (EXTRA_PERSON_CHARGE * noOfExtraPersons);

        // Step 4: add tax
        totalBill = totalBill + (TAX * totalBill);

        return (float) totalBill;
    }
}