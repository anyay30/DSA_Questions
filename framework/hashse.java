import java.util.*;
public class hashse{
    public static void main(String[] args) {
      Set<Integer> set=new HashSet<>();
      set.add(32);
      set.add(2);
      set.add(54);
      set.add(21);
      set.add(54);//only once allowed
      System.out.println(set);
      set.remove(54);
      System.out.println(set);
     System.out.println(set.contains(100));
     System.out.println(set.isEmpty());
     System.out.println(set.size());
    
}}