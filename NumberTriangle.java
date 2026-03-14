  public class NumberTriangle {

      public static void main(String[] args) {

          final int TOTAL_ROWS = 5;
          int number = 1;

          for (int row = 1; row <= TOTAL_ROWS; row++) {

            for (int col = 1; col <= row; col++) {

                System.out.print(number);

                if (col < row) {
                    System.out.print(" ");
                }

                number++; 
            }

            System.out.println(); 
          }
      }
  }