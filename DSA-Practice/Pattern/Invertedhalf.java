

public class Invertedhalf {

  public static void inverted_half_pattern(int n){
    //inner- number
    for(int i=1; i<=n; i++){
      //outer number
      for(int j=1; j<=n-i+1; j++){
        System.out.print(j+" ");
      }
      System.out.println();
    }
  }

    public static void main(String args[]){
     inverted_half_pattern(5);
    

  }
}
