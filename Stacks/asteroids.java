import java.util.Stack;

class asteroids {
    public static  int[] asteroidCollision(int[] a) {
        Stack < Integer > st = new Stack < > ();
        // boolean destroyed=false;
        for(int i=0;i<a.length;i++){
            if(a[i]>0) {st.push(a[i]);}
        
        else{
            while(!st.isEmpty() && st.peek()>0 && st.peek()<Math.abs(a[i])){
            st.pop();}
        
            if(!st.isEmpty() && st.peek()==Math.abs(a[i])){
            st.pop();
            // destroyed=true;
            }
          
            else if(st.isEmpty()|| st.peek()<0){
             st.push(a[i]);
             }
        }
     }
        int s = st.size();
        int[] result = new int[s];
        for (int i = s-1; i >= 0; i--) {
            result[i] = st.pop();
        }
        return result;

    }
    public static void main(String[] args) {
        int[] a={5,10,-5};
        int[] result=asteroidCollision(a);
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
    }

}



