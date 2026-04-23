class BookingSystem {

    public void processBooking() {

        System.out.println("Checking availability...");

        boolean available = true;

        if (!available) {
            System.out.println("Choose another date");
            return;
        }

        System.out.println("Booking confirmed");

        Payment payment = new Payment();
        if (payment.pay()) {
            System.out.println("Payment success");
        } else {
            System.out.println("Payment failed");
            return;
        }

        System.out.println("Notify admin");
        System.out.println("Assign tasks to contractors");
        System.out.println("Event completed");
    }
}