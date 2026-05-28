//code to do binary search using recursion
public class A2 {
    public static int recurse(int a[],int key,int l,int h){
if(l>h){
    return -1;
}
int m=(h+l)/2;
if(a[m]==key){
    return m;
}
else if(a[m]>key){
    return recurse(a,key,l,m-1);
}
else{
return recurse(a,key,m+1,h);
}
}
     public static void main(String[] args) {
        int array[]={7,8,5,2,0};
        int key=2;
        int r=recurse(array,key,0,array.length-1);
        if(r==-1){
            System.out.println("key "+key+" not found in array");
        }
        else{
            System.out.println("key "+key+" found in array");
        }
    }
}
