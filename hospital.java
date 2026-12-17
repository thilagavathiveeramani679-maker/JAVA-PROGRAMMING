public class hospital {
    String name;
    static void displayhospital() {
        System.out.println("Karthik's clinic");
    }
    void displaypatientname() {
        System.out.println("Patient name: " + name);
    }
    public static void main(String[] args) {
        hospital.displayhospital();
        hospital p1 = new hospital();
        p1.name = "Arun";
        p1.displaypatientname();
        hospital p2 = new hospital();
        p2.name = "Sonika";
        p2.displaypatientname();
    }
}