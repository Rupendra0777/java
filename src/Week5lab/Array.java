package Week5lab;

import java.util.ArrayList;
import java.util.List;

public class Array {
    public static void main(String[] args) {
        List<String> foods = new ArrayList<>();
        foods.add("aubergine");
        foods.add("broccoli");
        foods.add("cabbage");

        System.out.println(foods.get(0)); // "aubergine"
        System.out.println(foods.get(2)); // "cabbage"
        System.out.println(foods.size()); // 3
        System.out.println(foods.isEmpty()); // false

        foods.set(2, "ice cream");
        foods.add(0, "ice cream");
        foods.remove("broccoli");

        System.out.println(foods.toString()); // "[ice cream, aubergine, ice cream]"
        
        
        // two ways to create a string  Array
        
        //String[] days = new String[] {"sun", "mun", "tues"};
        String[] days = new String[4];
        int i;
        days[1] = "sunday";
        //days[7] = "holiday";
        
        for( i=0;i<days.length;i++){
        	String day = days[i];
        	System.out.println("day " + i + " " +  day);
        }
        
    }
//    public static String[] mapToUppercase(String[] array) {
//        String[] result = new String[array.length];
//        for (int i = 0; i < array.length; i++) {
//            result[i] = array[i].toUpperCase();
//        }
//        return result;
//    }
//    String[] names = {"ram", "sham"};
//    String[] upperNames = mapToUppercase(names);



}