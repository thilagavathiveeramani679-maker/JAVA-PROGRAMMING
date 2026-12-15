public class replace {
    public static void main(String[] args) {
        String str = "Python Java Java C++ Java";
        System.out.println(str.replace("Java","Python"));
        System.out.println(str.replaceFirst("Java","C++"));
        System.out.println(str.replaceAll("Java","Sonika"));

    }
    
}
