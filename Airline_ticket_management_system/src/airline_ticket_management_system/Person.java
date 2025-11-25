package airline_ticket_management_system;

/**
 *
 * @author USER
 */
public class Person {
    // اسم الشخص
    private String name;
    // رقم هوية الشخص أو معرفه
    private String id;

    // كونستركتر يحط الاسم والـ ID للشخص
    public Person(String name, String id) {
        this.name = name;
        this.id = id;
    }

    // جلب الاسم
    public String getName() { return name; }
    // تغيير الاسم لو احتجنا نعدله
    public void setName(String name) { this.name = name; }

    // جلب رقم الهوية
    public String getId() { return id; }
    // تغيير رقم الهوية
    public void setId(String id) { this.id = id; }

    // يعطي معلومات الشخص بشكل نص
    public String getInfo() {
        return "Name: " + name + ", ID: " + id;
    }
}

class Passenger extends Person {
    // كونستركتر الراكب، يرسل المعلومات للأب Person
    public Passenger(String name, String id) {
        super(name, id);
    }

    @Override
    public String getInfo() {
        // نرجع معلومات الراكب بصيغة توضح أنه راكب
        return "Passenger -> " + super.getInfo();
    }
}
