
//                                           to find largest element
// public class arrays {
//     public static void main (String args[]){
// int a[]={4,6,3,8,2,9};
// int largest,i;
// largest =a[0];
// for(i=0;i<a.length;i++){
//     if(a[i]>largest){
//         largest=a[i];
//         }
//       }
//       System.out.println(largest);
//     }
// }
//                                                or(by sorting)
// public class arrays {
//     public static void main (String args[]){
//         int i=0, n=6,s,p,t,largest;
//         int a[]={4,6,3,8,2,9};
//        for(p=0;p<n-1;p++){
// for(s=0;s<n-p-1;s++){
// if(a[s]>a[s+1]){
//     t=a[s];
//     a[s]=a[s+1];
//     a[s+1]=t;
// }
// }
// }for(i=0;i<n;i++)
// System.out.println(a[i]);
//     largest=a[n-1];
//     System.out.print(largest);
// }
//     }                   
//                                            by using function array.sort
// import java.util.*;
// class arrays{
//     static int sort(int arr[]){
//     Arrays.sort(arr);
//     return arr[arr.length-1];
//     }
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("size");
//         int n=sc.nextInt();
//         int a[]=new int[n];
//         for(int i=0;i<n;i++){
//          a[i]=sc.nextInt();}
//          System.out.println("largest element"+sort(a));
//         sc.close();
//     }
//     }      
    //                               to find second largest/smallest
//brute
// public class arrays {
//         public static void main (String args[]){
//             int i=0, n=6,s,p,t,largest=0,slargest=0;
//                     int a[]={4,6,3,8,2,9};
//                    for(p=0;p<n-1;p++){
//             for(s=0;s<n-p-1;s++){
//             if(a[s]>a[s+1]){
//                 t=a[s];
//                 a[s]=a[s+1];
//                 a[s+1]=t;
//             }
//             }
//             }
//             for(i=0;i<n;i++){
//             System.out.print(a[i]);
//                 largest=a[n-1];}
//                 System.out.println(largest);
//             for(i=n-2;i>=0;i--){
//                  if(a[i]!=largest){
//                     slargest=a[i];
//                 break;
//             }
//         }System.out.println(slargest);
            
//      }
// }                 
//                                    brute force using function                                    
// import java.util.*;
// class arrays
// {
// static private void getElements(int[] arr, int n)
// {
	
// 	Arrays.sort(arr);
// 	int small = arr[1];
// 	int large = arr[n - 2];
// 	System.out.println("Second smallest is "+small);
// 	System.out.println("Second largest is "+large);
// }
// public static void main(String[] args)
// {
// 	int[] arr = {1, 2, 4, 9,8, 7, 5};
// 	int n = arr.length;
// 	getElements(arr, n);
// }
// }
//                                                        better
// public class arrays {
//             public static void main (String args[]){
//                 int i=0, n=6,largest=0,slargest=0;
//                         int a[]={10,8,3,8,2,9};
//             for(i=0;i<n;i++){
//                 if(a[i]>largest){
//                     largest=a[i];
//                 }
//             }
//             for(i=0;i<n;i++){
//                 if(a[i]>slargest&&a[i]!=largest){
//                     slargest=a[i];
//                 }
//             }
//             System.out.println(largest);
//             System.out.println(slargest);
//       }
//      }                                             optimalsoln
// public class arrays {
//                 public static void main (String args[]){
//                     int i=0, n=6,largest,slargest=-1;
//                             int a[]={5,10,31,8,8,9};
//                             largest=a[0];
//                             for(i=1;i<n;i++){
//                                 if(a[i]>largest){
//                                     slargest=largest;
//                                     largest=a[i];
//                                 }
//                                 else if(a[i]<largest&&a[i]>slargest){
//                                   slargest=a[i];
//                                 }
//                             }
//                             System.out.println(largest);
//                             System.out.println(slargest);}
//             }
//                                         using funtion for slargets and ssmalest
//                                  to check if array is sorted or not
// class arrays{
//      static boolean isSorted(int a[],int n){
//         for(int i=1;i<a.length;i++){
    
// if(a[i]<a[i-1])
// return false;
//      }
// return true;
// }
// public static void main(String args[]){
//     int a[]={2,8,4,8,8,8,9},n=5;
//     System.out.println(isSorted(a,n));
// }
// }
//                 remove duplicates using two pointer method(optimal approach)
// import java.util.*;
// public class arrays{
//     public static void main(String[] args) {
//        int a[]={1,1,2,2,2,3,3,4,4,4,6,6,7,9};
//         int k=removeDup(a);
//         System.out.println("array after removing duplicates");
//         for(int i=0;i<k;i++){
//         System.out.println(a[i]+" ");
//     }
//     }
//         static int removeDup(int a[]){
//             int i=0;
//             for(int j=1;j<a.length;j++){
//                 if(a[i]!=a[j]){
//                 a[i+1]=a[j];    
//                 i++;  
//                   }
//                 }
//             return i+1;
//    }
// }