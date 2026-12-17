class Studentone {
    String studentName;
    int rollNo;
    int mark;
    void displayDetails() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Mark: " + mark);
    }
    public static void main(String[] args) {
        Studentone s1 = new Studentone();
        s1.studentName = "Thilaga";
        s1.rollNo = 109;
        s1.mark = 95;
        s1.displayDetails();
    }
}



        
