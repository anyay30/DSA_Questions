import java.util.Stack;

public class insert {
    public static void main(String[] args) {
        Stack<Integer> s=new Stack<>();
         s.push(3);
        s.push(5);
        s.push(6);
        s.push(8);
        s.push(9);
        System.out.println(s);
        int index=2;
        int x=4;
         Stack<Integer> rt=new Stack<>();
         while(s.size()>index){
            rt.push(s.pop());
         }
         s.push(x);
         while(rt.size()>0){
            s.push(rt.pop());
         }
         System.out.println(s);
    }
}
