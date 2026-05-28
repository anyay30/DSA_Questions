//remove consecutive subsequences 
import java.util.Stack;
public class subsequences {
    public static int[] remove(int[]a){
int n=a.length;
Stack<Integer> st=new Stack<>();
for(int i=0;i<n;i++){
    if(st.size()==0 || st.peek()!=a[i])
        st.push(a[i]);
    else if(a[i]==st.peek()){
        if(i==n-1||a[i]!=a[i+1])
        st.pop();
    }
}
int[] result=new int[st.size()];
int m=result.length;
for(int i=m-1;i>=0;i--){
    result[i]=st.pop();
}
return result;
    }
    public static void main(String[] args) {
        int[] a={1,2,2,3,10,10,10,4,4,4,5,7,7,7,2};
        int[] result=remove(a);
        for(int i=0;i<result.length;i++){
            System.out.println(result[i]+" ");
        }
    }

}
