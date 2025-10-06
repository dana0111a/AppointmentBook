public class Main {
    public static void main(String[] args) {
        AppointmentBook book = new AppointmentBook();

        System.out.println("Free block start in period 3 (20 min): " + book.findFreeBlock(3, 20));

        boolean made = book.makeAppointment(2, 4, 15);
        System.out.println("Appointment made: " + made);

        made = book.makeAppointment(2, 4, 50);
        System.out.println("Appointment made: " + made);
    }
}

