//better approach to find longest successive element 
// import java.util.*;
// public class longestsuccessive {
//     public static int longest(int[]a){
//     int n=a.length;
//     if(n==0)
//     return 0;
//     Arrays.sort(a);
//     int last=Integer.MIN_VALUE;
//     int c=0;
//     int lon=1;
//     for(int i=0;i<n;i++){
//     if(a[i]-1==last){
//     c+=1;
//     last=a[i];
//     }
 
//     else if(a[i]!=last){
//         c=1;
//         last=a[i];
//     }
//     lon=Math.max(lon,c);
//     }
//     return lon;
//     }

//     public static void main(String[] args) {
//         int a[]={100,300,3,8,2,6,4,5};
//         int ans=longest(a);
//         System.out.println(ans);
//     }
// }

//optimal approach 