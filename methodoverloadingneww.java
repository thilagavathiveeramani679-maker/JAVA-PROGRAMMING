public class methodoverloadingneww {
    static int div(int a,int b){
        return a/b ;
    }
    static int add(int c,int d,int e){
        return c + d + e;
    }
    static String printing(String a){
        return a;
    }
    public static void main(String[] args){
        System.out.println(div(4,2));
        System.out.println(add(10,20,70));
        System.out.println(printing("Thilaga"));
    }
}
