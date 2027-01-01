public class reversePyramid {
  public static void main(String[] args) {
    for (int r = 5; r >= 1; r--) {
      System.out.print("  ".repeat(5 - r));
      System.out.println("* ".repeat(2 * r - 1));
    }
  }
}
