
import java.util.Scanner;


class Main {
    public static void main(String[] args) {
        Scanner sc=new Scsnner(System.in);
      int  arr[]={1,2,3,5,99};

      for(int i=0;i<arr.length-1;i++){
          for(int j=arr[i];j<arr[i+1];j++){
              
          
          if(arr[i] != j){
              System.out.println(j);
          }
          }
      }
        
    
    }
}
