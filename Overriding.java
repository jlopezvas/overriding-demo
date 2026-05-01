class Device {
    void status() {
        System.out.println("This is a general device.");
    }
}

class Phone extends Device {
    @Override
    void status() {
        System.out.println("This is a phone device.");
    }
}

class Laptop extends Device {
    @Override
    void status() {
        System.out.println("This is a laptop device.");
    }
}

public class Overriding {
    public static void main (String[] args) {
        // Create instances of Device, Phone, and Laptop
        Device generalDevice = new Device();
        Device phoneDevice = new Phone();
        Device laptopDevice = new Laptop();

        // Call the status() method on each instance
        System.out.println("General Device Status:");
        generalDevice.status();

        System.out.println("\nPhone Device Status:");
        phoneDevice.status();

        System.out.println("\nLaptop Device Status:");
        laptopDevice.status();
    }
}
