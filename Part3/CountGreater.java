package Part3;

public class CountGreater {
    public static void main(String[] args) {
         int arr[] = {10,20,30,40,50};

         int num = 25;
         int count = 0;

         for(int i=0; i<arr.length; i++)
         {
            if(arr[i]>num)
            {
                count++;
                 System.out.println(arr[i]);
            }
         }
         System.out.println(count);
    }
}
