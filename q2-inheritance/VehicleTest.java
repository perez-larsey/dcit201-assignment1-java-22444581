// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 2: Inheritance (Vehicles) - test program

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class VehicleTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testVehicle();
        testTrotro();
        testTaxi();
        testIntercityBus();
        testVipBus();
        testPolymorphism();
        testRules();

        System.out.println();
        System.out.println("Passed: " + passed + "   Failed: " + failed);
    }

    private static void testVehicle() {
        System.out.println("\n=== Vehicle ===");
        Vehicle v = new Vehicle("GR-1234-24", 15, 5.0);
        check("getRegistrationNumber() returns the registration", v.getRegistrationNumber().equals("GR-1234-24"));
        check("getCapacity() returns 15", v.getCapacity() == 15);
        check("calculateFare(10) is 5.0 + 1.50 x 10 = 20.0", closeTo(v.calculateFare(20), 20.0));
        check("getDetails() shows reg and capacity",
              v.getDetails().equals("Reg: GR-1234-24 | Capacity: 15"));
        check("RATE_PER_KM is 1.50", closeTo(Vehicle.RATE_PER_KM, 1.5));
    }

    private static void testTrotro() {
        System.out.println("\n=== Trotro ===");
        Trotro t = new Trotro("GT-1111-24", 15, 2.0, "Circle - Kaneshie");
        check("Trotro is a Vehicle", t instanceof Vehicle);
        check("calculateFare(10) is 2.0 + 0.80 x 10 = 10.0", closeTo(t.calculateFare(20), 10.0));
        check("getDetails() adds the route",
              t.getDetails().equals("Reg: GT-1111-24 | Capacity: 15 | Route: Circle - Kaneshie"));
        check("getRoute() returns the route", t.getRoute().equals("Circle - Kaneshie"));
    }

    private static void testTaxi() {
        System.out.println("\n=== Taxi ===");
        Taxi plain = new Taxi("GE-2222-24", 5.0, false);
        Taxi cool = new Taxi("GE-3333-24", 5.0, true);
        check("taxi capacity is always 4", plain.getCapacity() == 4 && cool.getCapacity() == 4);
        check("taxi without A/C: fare is 5.0 + 15 = 20.0", closeTo(plain.calculateFare(10), 20.0));
        check("taxi with A/C: fare is 20% higher (24.0)", closeTo(cool.calculateFare(20), 24.0));
        check("getDetails() shows A/C: No",
              plain.getDetails().equals("Reg: GE-2222-24 | Capacity: 4 | A/C: No"));
        check("getDetails() shows A/C: Yes",
              cool.getDetails().equals("Reg: GE-3333-24 | Capacity: 4 | A/C: Yes"));
        check("isAirConditioned() is true for the A/C taxi", cool.isAirConditioned());
    }

    private static void testIntercityBus() {
        System.out.println("\n=== IntercityBus ===");
        IntercityBus b = new IntercityBus("GB-4444-24", 50, 10.0, "STC");
        check("getCompany() returns STC", b.getCompany().equals("STC"));
        check("fare uses the normal Vehicle formula: 10.0 + 15 = 25.0", closeTo(b.calculateFare(20), 25.0));
        check("getDetails() adds the company",
              b.getDetails().equals("Reg: GB-4444-24 | Capacity: 50 | Company: STC"));
        check("IntercityBus does not override calculateFare()", !declaresMethod(IntercityBus.class, "calculateFare"));
        check("IntercityBus overrides getDetails()", declaresMethod(IntercityBus.class, "getDetails"));
    }

    private static void testVipBus() {
        System.out.println("\n=== VipBus ===");
        VipBus vip = new VipBus("GV-5555-24", 40, 10.0, "OA", true);
        VipBus plainVip = new VipBus("GV-6666-24", 40, 10.0, "OA", false);
        check("VipBus is an IntercityBus", vip instanceof IntercityBus);
        check("VipBus fare is 1.5 x 25.0 = 37.5", closeTo(vip.calculateFare(20), 37.5));
        check("getCompany() works through VipBus", vip.getCompany().equals("OA"));
        check("getDetails() shows Wi-Fi: Yes",
              vip.getDetails().equals("Reg: GV-5555-24 | Capacity: 40 | Company: OA | Wi-Fi: Yes"));
        check("getDetails() shows Wi-Fi: No",
              plainVip.getDetails().equals("Reg: GV-6666-24 | Capacity: 40 | Company: OA | Wi-Fi: No"));
        check("hasWifi() is true for the Wi-Fi bus", vip.hasWifi());
    }

    private static void testPolymorphism() {
        System.out.println("\n=== Polymorphism: one array, different fares ===");
        Vehicle[] fleet = {
            new Vehicle("GR-1234-24", 15, 5.0),
            new Trotro("GT-1111-24", 15, 2.0, "Circle - Kaneshie"),
            new Taxi("GE-3333-24", 5.0, true),
            new IntercityBus("GB-4444-24", 50, 10.0, "STC"),
            new VipBus("GV-5555-24", 40, 10.0, "OA", true)
        };
        double[] expected = {20.0, 10.0, 24.0, 25.0, 37.5};

        for (int i = 0; i < fleet.length; i++) {
            check("fleet[" + i + "] fare for 20 km is " + expected[i],
                  closeTo(fleet[i].calculateFare(20), expected[i]));
        }
        System.out.println();
        for (Vehicle v : fleet) {
            System.out.println(v.getDetails() + " | fare for 10 km: " + v.calculateFare(20));
        }
    }

    private static void testRules() {
        System.out.println("\n=== Rules ===");
        check("getRegistrationNumber() is final",
              Modifier.isFinal(methodModifiers(Vehicle.class, "getRegistrationNumber")));
        check("registrationNumber field is private",
              Modifier.isPrivate(fieldModifiers(Vehicle.class, "registrationNumber")));
        check("capacity field is private",
              Modifier.isPrivate(fieldModifiers(Vehicle.class, "capacity")));
        check("baseFare field is protected",
              Modifier.isProtected(fieldModifiers(Vehicle.class, "baseFare")));
        check("Trotro overrides calculateFare()", declaresMethod(Trotro.class, "calculateFare"));
        check("Taxi overrides calculateFare()", declaresMethod(Taxi.class, "calculateFare"));
        check("VipBus overrides calculateFare()", declaresMethod(VipBus.class, "calculateFare"));
    }

    //Helper 

    // Prints PASS or FAIL for one check and keeps count
    private static void check(String label, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + label);
        } else {
            failed++;
            System.out.println("FAIL: " + label);
        }
    }

    // Compares two doubles, allowing for tiny rounding errors
    private static boolean closeTo(double a, double b) {
        return Math.abs(a - b) < 0.0001;
    }

    private static boolean declaresMethod(Class<?> c, String name) {
        for (Method m : c.getDeclaredMethods()) {
            if (m.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    private static int fieldModifiers(Class<?> c, String name) {
        try {
            return c.getDeclaredField(name).getModifiers();
        } catch (NoSuchFieldException e) {
            return 0;
        }
    }

    private static int methodModifiers(Class<?> c, String name) {
        try {
            return c.getMethod(name).getModifiers();
        } catch (NoSuchMethodException e) {
            return 0;
        }
    }
}