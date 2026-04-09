

public class Stringcompare {
  public static void main(String args[]){
      String s1 = "Tony";
      String s2 = "Tony";
      String s3 = new String("Tony");

      // if(s1 == s2){
      //   System.out.println("String are equle");
      // }else{
      //   System.out.println("String are not equle");
      // }

      // if(s1 == s3){
      //   System.out.println("String are equle");
      // }else{
      //   System.out.println("String are not equle");
      // }

      if(s1.equals(s3)){
        System.out.println("String are equle");
      }else{
        System.out.println("String are not equle");
      }

  }
}



// //Substring

// public static String substring(String str, int si, int ei) {
//   String substr = "";
//   for(int i=si; i<ei; i++){
//     substr += str.charAt(i);
//   }
//   return substr;
  
//  }

//  public static void main(String args[]){
//   String str = "HelloWorld";
//   System.out.println(str.substring(str, 0, 5))
//  }
// }