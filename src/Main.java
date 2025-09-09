import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        String str="chandan";
        char[] arr=str.toCharArray();
        String string1 = new StringBuffer(str).reverse().toString();
        String string = new StringBuilder(str).reverse().toString();
        System.out.println("Revers String.bulider..."+string);
        System.out.println("Revers String. buffer..."+string1);

        List<Character> list= new ArrayList<>();
        System.out.println(arr.length);
       for(int i=arr.length-1;i>=0;i--){

           System.out.print(arr[i]+",");
           list.add(arr[i]);
       }
       list.forEach(System.out::println);
    }
}