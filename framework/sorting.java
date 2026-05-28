// import java.util.*;
// //insertion
// public class sorting {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter no of terms");
//         int n=sc.nextInt();
//         int a[]=new int[n];
//         System.out.println("enter elements");
//         for(int i=0;i<n;i++){
//             a[i]=sc.nextInt();
//         }
//         for(int i=0;i<=n-1;i++){
//             int j=i;
//            while(j>0&&a[j-1]>a[j]){
//            int temp;
//            temp=a[j-1];
//            a[j-1]=a[j];
//            a[j]=temp;
//            j--;
//            }
//         }
//          System.out.println("sorted array: ");
//          for(int i=0;i<n;i++){
//             System.out.println(a[i]);
//          }
//          System.out.println();}
//                                            insertion sort
// import java.util.*;
// //insertion
// public class sorting {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter no of terms");
//         int n=sc.nextInt();
//         int a[]=new int[n];
//         System.out.println("enter elements");
//         for(int i=0;i<n;i++){
//             a[i]=sc.nextInt();
//         }
//         for(int i=0;i<=n-1;i++){
//             int j=i;
//             while(j>0&&a[j-1]>a[j]){
//                 int temp=a[j-1];
//                 a[j-1]=a[j];
//                 a[j]=temp;
//                 j--;
//             }
//         }
//         System.out.println("sorted array:");
//         for(int i=0;i<n;i++){
//             System.out.println(a[i]);
//         }


//         sc.close();
//     }
    
//                                                merge sort
// import java.util.*;
// public class sorting {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter no of terms");
//         int n=sc.nextInt();
//         int a[]=new int[n];
//         System.out.println("enter elements");
//         for(int i=0;i<n;i++){
//             a[i]=sc.nextInt();
//         }    
        
//         sc.close(); 
//     }
// }
//                                              
//                                          Quick sort
// import java.util.*;
// class Solution{
// static int partition(List<Integer>arr,int low,int high){
//     int pivot=arr.get(low);
//     int i=low;
//     int j=high;
//     while(i<j){
//         while(arr.get(i)<=pivot&&i<=high-1){
//             i++;
//         }
//         while(arr.get(j)>pivot&&j>=low+1){
//             j--;
//         }
//         if(i<j){
//             int temp=arr.get(i);
//             arr.set(i,arr.get(j));
//             arr.set(j,temp);
//         }
//     }
//     int temp=arr.get(low);
//     arr.set(low,arr.get(j));
//     arr.set(j,temp);
//     return j;}
//     static void qs(List<Integer>arr,int low,int high){
//         if(low<high){
//             int pIndex=partition(arr,low,high);
//             qs(arr,low,pIndex-1);
//             qs(arr,pIndex+1,high); 
//         }
//     }
// public static List<Integer>quickS(List<Integer>arr){
// qs(arr,0,arr.size()-1);
// return arr;
// }
// }
// public class sorting{
//     public static void main(String[] args) {
//         List<Integer>arr=new ArrayList<>();
//         arr=Arrays.asList(new Integer[]{4,6,2,5,7,9,1,3});
//         int n=arr.size();
//         System.out.println("before using sorting");
// for(int i=0;i<n;i++){
//     System.out.println(arr.get(i)+" ");
// }
// System.out.println();
// arr=Solution.quickS(arr);
// System.out.println("after insertion");
// for(int i=0;i<n;i++){
// System.out.print(arr.get(i)+" ");
// }
// System.out.println();
//     }
// }

