//code to do linear search using recursion 
class A1{
    public static int recurse(int a[],int key,int idx){
    if(idx==a.length){
        return -1;
    }
    if(a[idx]==key){
     return idx;
    }
    //recursive call
    return recurse(a,key,idx+1);
    }
    public static void main(String[] args) {
        int array[]={7,8,5,2,0};
        int key=9;
        int r=recurse(array,key,0);
        if(r==-1){
            System.out.println("key "+key+" not found in array");
        }
        else{
            System.out.println("key "+key+" found in array");
        }
    System.out.println("Anya Yadav,2300320130060");
    }
}