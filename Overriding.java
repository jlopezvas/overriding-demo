class Device {
	
	String name;
	
	Device(String name) {
		this.name = name;
	}
	
    void status() {
        System.out.println(name + " is a general device.");
    }
}

class Phone extends Device {
	
	Phone(String name) {
		super(name);
	}
	
    @Override
    void status() {
        System.out.println(name + " is a phone device.");
    }
}

class Laptop extends Device {
	
	Laptop(String name) {
		super(name);
	}
	
    @Override
    void status() {
        System.out.println(name + " is a laptop device.");
    }
}

public class Overriding {
    public static void main (String[] args) {
        // Create instances of Device, Phone, and Laptop
        Device generalDevice = new Device("Generic Device");
        Device phoneDevice = new Phone("iPhone");
        Device laptopDevice = new Laptop("MacBook");

        // Call the status() method on each instance
        System.out.println("General Device Status:");
        generalDevice.status();

        System.out.println("\nPhone Device Status:");
        phoneDevice.status();

        System.out.println("\nLaptop Device Status:");
        laptopDevice.status();
    }
}
