public class split {
    public static void main(String[] args){
        String str = "Java,Python,C++";
        System.out.println(str);
        String[] arr = str.split(",");
        for(int i = 0;i < arr.length ; i ++){
            System.out.println(arr[i]);
        }
    }
    
}
