public class Arrayy2 {
    public static void main(String[] args) {
        int arr[] = {1,4,5,2,5,6,7,8};
        int sum =0;
        for(int i =0; i < arr.length; i++){
            sum = sum + arr[i];
        }
        int avg = sum / arr.length;
        System.out.println("Sum : "+sum+"\nAverage: "+avg);
    }
}
