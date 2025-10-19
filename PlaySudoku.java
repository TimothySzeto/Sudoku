// Your name here
// CS 143
// HW Title and Core Topics: HW #1: Sudoku #1 (Board Setup)
//
// This program will create an object of my SudokuBoard class and print the sudoku board
//
// pre: and post: comments before each method in your class


public class PlaySudoku{
   
   //pre: none
   //post: print the sudoku board to the console
   public static void main(String[] args) throws Exception{
      SudokuBoard sudoku = new SudokuBoard("data1-1-1.sdk");
      System.out.println(sudoku);
   }


}

/*
 2  1 5  3
  54   71 
  1 2 3 8 
 6 28 73 4
          
 1 53 98 6
  2 7 1 6 
  81   24 
 7  4 2  1
 
 */