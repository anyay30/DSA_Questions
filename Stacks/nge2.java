// //bruteforce approach for next greater element 2
// import java.util.Stack;
// class nge2 {
//      public static int[] nextGreaterElements(int[] nums) {
//     int n = nums.length;
//     int idx;
//         int nge[] = new int[n];
//            Stack < Integer > st = new Stack < > ();
//            for (int i = 0; i <n; i++) {
//             nge[i]=-1;
//             for(int j=1;j<n;j++){
//              idx=(i+j)%n;
//               if(nums[idx]>nums[i]){
//               nge[i]=nums[idx];
//               break;
//             }
//             }
//             }
//             return nge;
//     }

//     public static void main(String[] args) {
//         int[] a={1,2,1};
//         int[] nge=nextGreaterElements(a);
//         for(int i=0;i<nge.length;i++){
//             System.out.println(nge[i]);
//         }
//     }
// }//worked