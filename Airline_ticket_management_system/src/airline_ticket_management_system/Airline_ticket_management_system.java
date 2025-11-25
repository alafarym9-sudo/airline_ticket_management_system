
package airline_ticket_management_system;

import java.util.ArrayList;
import java.util.Scanner;


public class Airline_ticket_management_system {

    /**
     * @param args the command line arguments
     */
   public static void main(String[] args) {
        // هنا نجهّز سكانر عشان ناخذ إدخال المستخدم
        Scanner input = new Scanner(System.in);
        // نظام التذاكر اللي بنتعامل معه
        TicketSystem ticketSystem = new TicketSystem();
        // مصفوفة نخزن فيها الرحلات
        ArrayList<Flight> flights = new ArrayList<>();

        // نستدعي الدالة اللي تجهز رحلات افتراضية بالبداية
        Flight.initializeFlights(flights);

        // لوب تستمر لين المستخدم يختار خروج
        while (true) {
            System.out.println("===== Welcome to ALafari Airport =====");
            System.out.println("=====   Airline System Menu   =====");
            System.out.println("1. Add Flight"); // إضافة رحلة
            System.out.println("2. View Flights"); // عرض الرحلات
            System.out.println("3. Add Ticket"); // إضافة تذكرة
            System.out.println("4. View Available Tickets"); // عرض التذاكر المتاحة
            System.out.println("5. Book Ticket"); // حجز تذكرة
            System.out.println("6. Cancel Ticket"); // إلغاء تذكرة
            System.out.println("7. View Booked Tickets Summary"); // ملخص التذاكر المحجوزة
            System.out.println("0. Exit"); // خروج
            System.out.println("========================================");
            System.out.print("\nChoose: ");

            int choice = input.nextInt(); // نقرأ اختيار المستخدم
            input.nextLine(); // نزيل أي newline بعد الإدخال

            switch (choice) {
                case 1:
                    // إدخال بيانات الرحلة الجديدة
                    System.out.print("Flight Number: "); String fnum = input.nextLine();
                    System.out.print("Departure: "); String dep = input.nextLine();
                    System.out.print("Destination: "); String dest = input.nextLine();
                    System.out.print("Departure Time: "); String dt = input.nextLine();
                    System.out.print("Arrival Time: "); String at = input.nextLine();
                    System.out.print("Price: "); double price = input.nextDouble();
                    input.nextLine();

                    // نضيف الرحلة للمصفوفة
                    flights.add(new Flight(fnum, dep, dest, dt, at, price));
                    System.out.println("Flight added successfully!"); // تأكيد إضافة الرحلة
                    break;

                case 2:
                    // عرض الرحلات
                    if (flights.isEmpty()) {
                        System.out.println("No flights found."); // اذا ما فيه رحلات
                    } else {
                        System.out.println("\n=== Available Flights ===");
                        int idx = 1;
                        // نطبع الرحلات وحدة وحدة
                        for (Flight f : flights) {
                            System.out.println(idx + ". " + f.getDeparture() + " -> " + f.getDestination() +
                                    " (" + f.getFlightNumber() + "), Departure: " + f.getDepartureTime() +
                                    ", Arrival: " + f.getArrivalTime() + ", Price: " + f.getPrice() + "$");
                            idx++;
                        }
                        System.out.println("========================");
                    }
                    break;

                case 3:
                    // إدخال معلومات الراكب والتذكرة
                    System.out.print("Passenger Name: "); String pn = input.nextLine();
                    System.out.print("Passenger ID: "); String pid = input.nextLine();
                    System.out.print("Flight Number: "); String fn = input.nextLine();
                    System.out.print("Seat Class: "); String sc = input.nextLine();

                    Passenger p = new Passenger(pn, pid); // إنشاء راكب
                    Flight found = Flight.findFlight(flights, fn); // نبحث عن الرحلة
                    if (found == null) System.out.println("Flight not found!");
                    else {
                        // نضيف التذكرة للنظام
                        ticketSystem.addTicket(new Ticket(p, fn, sc, found.getPrice()));
                        // نربط الراكب بالرحلة
                        found.addPassenger(p);
                    }
                    break;

                case 4:
                    // طباعة التذاكر المتاحة
                    ticketSystem.printAvailableTickets();
                    break;

                case 5:
                    // معلومات حجز تذكرة
                    System.out.print("Passenger Name: "); String bpn = input.nextLine();
                    System.out.print("Passenger ID: "); String bid = input.nextLine();
                    System.out.print("Flight Number: "); String bfn = input.nextLine();

                    Passenger bp = new Passenger(bpn, bid); // إنشاء راكب جديد
                    Flight flightToBook = Flight.findFlight(flights, bfn); // محاولة إيجاد الرحلة
                    if (flightToBook != null) {
                        // نضيف الراكب للرحلة
                        flightToBook.addPassenger(bp);
                        // ونسجل الحجز في النظام
                        ticketSystem.bookTicket(bp, bfn);
                    } else System.out.println("Flight not found!");
                    break;

                case 6:
                    // إدخال رقم الرحلة لإلغاء التذكرة
                    System.out.print("Flight Number: ");
                    String cfn = input.nextLine();
                    ticketSystem.cancelTicket(cfn, flights);
                    break;

                case 7:
                    // عرض ملخص بالتذاكر المحجوزة
                    ticketSystem.printBookedSummary();
                    break;

                case 0:
                    // خروج من البرنامج
                    System.out.println("Goodbye!");
                    return;

                default:
                    // لو المستخدم كتب رقم غلط
                    System.out.println("Invalid option.");
            }
        }
    }
}

