public class Main {
  public static void main(String[] args) {
    int i = 0;
    while (i < 5) {
      System.out.println("LOOP");
      i++;
    }
  }
  // i = 5 (A)
  // i = 1; i < 5 (B)
  // i < 5 (C)
  // i < 5; i = i +1 (D)
  // while(条件式) {処理} boolean型を戻すこと
}