
class longestsubarr{
    public static void main(String args[]){
    int a[]={1,2,3,1,1,1,1,4,2,3};
    int x=5;
    int len=0; int sum=0;
    for(int i=0;i<a.length;i++){
      for(int j=i;j<a.length;j++){
        //int sum=0;
        sum+=a[j];
        // for(int k=i;k<j;k++){
        //     sum=sum+a[k];}
      
            if(sum==x){
                len=Math.max(len,j-i+1);
            }
        }
    }

}
}