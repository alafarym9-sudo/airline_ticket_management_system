package airline_ticket_management_system;

import java.util.ArrayList;

/**
 *
 * @author USER
 */
public class Flight{
    // رقم الرحلة
    private String flightNumber;
    // مدينة المغادرة
    private String departure;
    // مدينة الوصول
    private String destination;
    // وقت المغادرة
    private String departureTime;
    // وقت الوصول
    private String arrivalTime;
    // سعر الرحلة
    private double price;

    // قائمة الركاب اللي راكبين في هذي الرحلة
    private ArrayList<Passenger> passengers = new ArrayList<>();
    // رقم يبدأ منه IDs للرحلات
    private static int ID_start = 0;
    // الـ ID الخاص بكل رحلة
    private int ID;

    // كونستركتر كامل للرحلة
    public Flight(String flightNumber, String departure, String destination,
                  String departureTime, String arrivalTime, double price) {
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.ID = ID_start++; // كل رحلة تحصل رقم ID جديد
    }

    // كونستركتر مختصر لو ما نعرف باقي المعلومات
    public Flight(String flightNumber, String departure, String destination) {
        this(flightNumber, departure, destination, "Unknown", "Unknown", 0);
    }

    // ======== Getters ========
    public String getFlightNumber() { return flightNumber; }
    public String getDeparture() { return departure; }
    public String getDestination() { return destination; }
    public String getDepartureTime() { return departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public double getPrice() { return price; }
    public int getID() { return ID; }
    public ArrayList<Passenger> getPassengers() { return passengers; }

    // ======== Setters (إضافات جديدة) ========
    // تغيير رقم الرحلة
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    // تغيير مدينة المغادرة
    public void setDeparture(String departure) { this.departure = departure; }
    // تغيير مدينة الوصول
    public void setDestination(String destination) { this.destination = destination; }
    // تغيير وقت المغادرة
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    // تغيير وقت الوصول
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    // تغيير السعر
    public void setPrice(double price) { this.price = price; }

    // إضافة راكب للرحلة
    public void addPassenger(Passenger p) {
        if (!hasPassenger(p.getId())) { // نتأكد الراكب مو مضاف من قبل
            passengers.add(p);
        }
    }

    // نشوف اذا الراكب موجود أصلاً
    public boolean hasPassenger(String passengerId) {
        for (Passenger p : passengers) {
            if (p.getId().equals(passengerId)) return true;
        }
        return false;
    }

    // نجيب راكب عن طريق رقم هويته
    public Passenger getPassengerById(String passengerId) {
        for (Passenger p : passengers) {
            if (p.getId().equals(passengerId)) return p;
        }
        return null;
    }

    // حذف راكب من الرحلة
    public boolean removePassengerById(String passengerId) {
        Passenger p = getPassengerById(passengerId);
        if (p != null) {
            passengers.remove(p);
            return true;
        }
        return false;
    }

    // تحديث السعر
    public void updatePrice(double newPrice) { this.price = newPrice; }

    // تحديث أوقات الرحلة
    public void updateTimes(String departureTime, String arrivalTime) {
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    @Override
    public String toString() {
        // طباعة معلومات الرحلة بشكل جميل
        String details = "Flight ID: " + ID + ", Flight Number: " + flightNumber +
                ", From: " + departure + " To: " + destination +
                ", Departure: " + departureTime + ", Arrival: " + arrivalTime +
                ", Price: " + price + "$\nPassengers: ";
        
        // اذا ما فيه ركاب
        if (passengers.isEmpty()) details += "No passengers yet.";
        else {
            // نطبع أسماء الركاب
            for (Passenger p : passengers) details += p.getName() + ", ";
            details = details.substring(0, details.length() - 2);
        }
        return details;
    }

    // هنا نسوي رحلات جاهزة تحطها في البداية
    public static void initializeFlights(ArrayList<Flight> flights) {
        flights.add(new Flight("F1", "Doha", "Cairo", "08:00", "10:00", 750));
        flights.add(new Flight("F2", "Doha", "Riyadh", "09:00", "11:00", 940));
        flights.add(new Flight("F3", "Doha", "Amman", "10:00", "12:00", 870));
        flights.add(new Flight("F4", "Doha", "Beirut", "11:00", "13:30", 830));
        flights.add(new Flight("F5", "Doha", "Muscat", "12:00", "14:00", 790));
        flights.add(new Flight("F6", "Doha", "Kuwait", "13:00", "15:00", 910));
        flights.add(new Flight("F7", "Doha", "Baghdad", "14:00", "16:00", 980));
        flights.add(new Flight("F8", "Doha", "Tripoli", "15:00", "17:30", 1020));
        flights.add(new Flight("F9", "Doha", "Algiers", "16:00", "19:00", 1130));
        flights.add(new Flight("F10", "Doha", "Sana'a", "17:00", "20:00", 1050));
    }

    // نبحث عن رحلة برقم الرحلة
    public static Flight findFlight(ArrayList<Flight> flights, String flightNumber) {
        for (Flight f : flights) {
            if (f.getFlightNumber().equals(flightNumber)) return f;
        }
        return null;
    }
}

class Ticket {
    // معلومات التذكرة
    private Passenger passenger;
    private String flightNumber;
    private String seatClass;
    private double price;

    // كونستركتر كامل للتذكرة
    public Ticket(Passenger passenger, String flightNumber, String seatClass, double price) {
        this.passenger = passenger;
        this.flightNumber = flightNumber;
        this.seatClass = seatClass;
        this.price = price;
    }

    // كونستركتر يعطي سعر ثابت لو ما تحدد السعر
    public Ticket(Passenger passenger, String flightNumber, String seatClass) {
        this(passenger, flightNumber, seatClass, 500);
    }

    // ===== Getters =====
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public String getFlightNumber() { return flightNumber; }
    public String getSeatClass() { return seatClass; }
    public double getPrice() { return price; }
    public String getPassengerName() { return passenger.getName(); }

    // ===== Setters الجديدة =====
    // تغيير رقم الرحلة للتذكرة
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    // تغيير درجة المقعد
    public void setSeatClass(String seatClass) { this.seatClass = seatClass; }
    // تغيير سعر التذكرة
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        // طباعة تفاصيل التذكرة
        return "Passenger: " + passenger.getName() +
                ", Flight: " + flightNumber +
                ", Class: " + seatClass +
                ", Price: " + price + "$";
    }
}

class TicketSystem {
    // تذاكر موجودة وجاهزة للحجز
    private ArrayList<Ticket> availableTickets = new ArrayList<>();
    // تذاكر محجوزة
    private ArrayList<Ticket> bookedTickets = new ArrayList<>();

    // إضافة تذكرة للنظام
    public void addTicket(Ticket t) {
        boolean exists = false;
        // نتأكد ما نكرر نفس التذكرة
        for (Ticket ticket : availableTickets) {
            if (ticket.getFlightNumber().equals(t.getFlightNumber()) &&
                ticket.getPassengerName().equals(t.getPassengerName()) &&
                ticket.getSeatClass().equalsIgnoreCase(t.getSeatClass())) {
                exists = true;
                break;
            }
        }
        if (!exists) availableTickets.add(t);
    }

    // حجز تذكرة لراكب
    public void bookTicket(Passenger p, String flightNumber) {
        Ticket t = null;
        // نبحث عن تذكرة برقم الرحلة
        for (Ticket ticket : availableTickets) {
            if (ticket.getFlightNumber().equals(flightNumber)) {
                t = ticket;
                break;
            }
        }
        // لو لقينا تذكرة نحجزها
        if (t != null) {
            bookedTickets.add(t);
            availableTickets.remove(t);
            t.setPassenger(p); // نربط الراكب بالتذكرة
            System.out.println("Ticket booked for " + p.getName());
        } else {
            System.out.println("Ticket not found!");
        }
    }

    // إلغاء تذكرة بناءً على رقم الرحلة
    public void cancelTicket(String flightNumber, ArrayList<Flight> flights) {
        boolean found = false;
        // نمشي من آخر القائمة عشان الحذف ما يخرب الترتيب
        for (int i = bookedTickets.size() - 1; i >= 0; i--) {
            Ticket t = bookedTickets.get(i);
            if (t.getFlightNumber().equals(flightNumber)) {
                // نشيل الراكب من الرحلة بعد الإلغاء
                Flight flight = Flight.findFlight(flights, flightNumber);
                if (flight != null) flight.removePassengerById(t.getPassenger().getId());

                availableTickets.add(t); // نرجعها كمتاحة
                bookedTickets.remove(i); // ونشيلها من المحجوز
                found = true;
            }
        }
        if (found) System.out.println("Ticket(s) cancelled for flight " + flightNumber + ".");
        else System.out.println("Ticket not found!");
    }

    // عرض التذاكر المتاحة
    public void printAvailableTickets() {
        if (availableTickets.isEmpty()) System.out.println("No tickets available.");
        else {
            System.out.println("\n=== Available Tickets ===");
            for (Ticket t : availableTickets) System.out.println(t);
        }
    }

    // عرض ملخص التذاكر المحجوزة
    public void printBookedSummary() {
        if (bookedTickets.isEmpty()) {
            System.out.println("No booked tickets.");
            return;
        }
        double total = 0;
        System.out.println("\n=== Booked Tickets ===");
        for (Ticket t : bookedTickets) {
            System.out.println(t);
            total += t.getPrice(); // جمع الأسعار
        }
        System.out.println("Total Price = " + total + "$");
    }
}

