





class Main {
    public static void main(String[] args) {

  int [] arr=new int[6];
  arr[0]=10;
  arr[1]=20;
  arr[3]=40;
  arr[2]=30;
  arr[5]=50;
int [] reverse=new int[arr.length];

for(int i=0;i<arr.length;i++){
    reverse[i]=arr[arr.length-1-i];
      
}
int c=0;
for(int j: arr){
    reverse[arr.length-1-c]=j;
 System.out.println(reverse[c]);
 c++;
}
    }
}
