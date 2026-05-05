package com.pluralsight;

public class main {
    public static void main(String[] args) {

        // ROOM TEST
        Room room = new Room(2, 150.00, false, false);

        System.out.println(room.isAvailable()); // true

        room.checkIn();
        System.out.println(room.isAvailable()); // false

        room.checkOut();
        System.out.println(room.isDirty()); // true

        room.cleanRoom();
        System.out.println(room.isAvailable()); // true


        // EMPLOYEE TEST
        Employee emp = new Employee(1, "Alice", "Front Desk", 20.0, 0);

        emp.punchIn(9);
        emp.punchOut(17);

        System.out.println("Total Hours: " + emp.getRegularHours()); // 8
        System.out.println("Total Pay: " + emp.getTotalPay());
    }
}