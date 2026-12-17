class student{
    String name;
    static void changename(student s){
        s.name = "xyz";
    }
    public static void main(String[] args){
        student s1 = new student();
        s1.name = "ABC";
        System.out.println("before:" +s1.name);
        changename(s1);
        System.out.println("after:" +s1.name);
    }
}

