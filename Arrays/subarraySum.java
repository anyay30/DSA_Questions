// Bruteforce for counting the number of subaarays in a given array having sum k
// import java.util.*;
// class subarraySum {
//     public static void main(String[] args) {
//      Scanner sc=new Scanner(System.in);
//     System.out.print("enter no of terms in array:");
//     int n=sc.nextInt();
//     int count=0;
//    System.out.println("enter sum number:");
//     int x=sc.nextInt();
//     int a[]=new int[n];
//        System.out.println("enter the array:");
//     for(int m=0;m<n;m++){
//         a[m]=sc.nextInt();
//     }
//     for(int i=0;i<n;i++){
//         for(int j=i;j<n;j++){
//          int sum=0;
//          for(int k=i;k<=j;k++)
//             sum+=a[k];
//             if(sum==x)
//             count++;
//         }
//     }
//     System.out.println("the count of subarray is "+count);

// }
//}
//                             better