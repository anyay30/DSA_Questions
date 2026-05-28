// class hashing{
// public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     System.out.println("enter the size of array");
//     int n=sc.nextInt();
//     int a[]=new int[n];
//     System.out.println("enter the elements of array");
//     for(int i=0;i<n;i++){
//         a[i]=sc.nextInt();
//     }
//     int hash[]=new int[100];
//     for(int i=0;i<n;i++){
//         hash[a[i]]=hash[a[i]]+1;
//     }
//     System.out.println("enter the number of queries");
//     int q=sc.nextInt();
//     while(q--!=0){
//         int number;
//         number=sc.nextInt();
//     System.out.println(hash[number]);    }
// }
// }                                   hashing of lower or upper case characters only
// import java.util.*;
// class hashing{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter the string");
//         String s=sc.nextLine(); 
//         int hash[]=new int[26];
//         for(int i=0;i<s.length();i++){
//         char ch=s.charAt(i);
//         if(ch>='a'&&ch<='z'){
//             hash[s.charAt(i)-'a']++;}
//         }
//         System.out.println("enter number of queries");
//         int q;
//         q=sc.nextInt();
//         while(q-->0){
//             char c;
//             c=sc.next().charAt(0);
//             if(c>='a'&&c<='z'){
//             System.out.println(hash[c-'a']);
//          }
//         }
//        sc.close();
// }
// }
  //                                       hashing of all characters 
// import java.util.*;
// class hashing {

//     public static void main(String[] args) {
//         Scanner scan= new Scanner(System.in);

//         String s;
//           System.out.println("enter the string");
//         s = scan.next();

//         //precompute:
//         int[] hash = new int[256];
//         for (int i = 0; i < s.length(); i++) {
//             hash[s.charAt(i)]++;
//         }

//         int q;
// System.out.println("enter the no of queries");
//         q = scan.nextInt();
// System.out.println("enter queries");
//         while (q-- > 0) {
//             char c;
//             c = scan.next().charAt(0);
//             // fetch:
//             System.out.println(hash[c]);
//         }
//         scan.close();
//     }
// }                                     hashmaps
import java.util.*;
class hashing{
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n;
    System.out.println("enter number of elements");
    n=sc.nextInt();
    int arr[]=new int[n];
    System.out.println("enter elements");
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();}
        HashMap<Integer,Integer>
        mp=new HashMap<>();
        for(int i=0;i<n;i++){
            int key=arr[i];
            int freq=0;
            if(mp.containsKey(key))
            freq=mp.get(key);
            freq++;
            mp.put(key,freq);
        }
        System.out.println("enter number of queries");
        int q;
        q=sc.nextInt();
        System.out.println("enter queries");
        while(q-->0){
            int number;
            number=sc.nextInt();
            if(mp.containsKey(number))
            System.out.println(mp.get(number));
            else 
            System.out.println(0);
        }
sc.close();
        }
    }
