
//Program to convert array to ArrayList 
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayToArrayList 
{
    public static void main(String[] args) 
    {
        String[] arr = { "Rahul", "Shivam", "Tanuja" };
        ArrayList<String> list = new ArrayList<>(Arrays.asList(arr));
        System.out.println(list);
    }
}