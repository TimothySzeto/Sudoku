// My name: Timothy Szeto
// CS 143
// HW Core Topics: Sudoku #3 (solve)
//
// This program will have a 2D Array as its field, a method to return sudoku board and the constuctor  
// to read input from a file and store information of the sudoku board into the 2D Array.
// It will also have a method isValid to test if the sudoku is valid or not and have a mothod isSolved
// to see if the sudoku is solved.
// Now, it has a recursive solve method to solve the sudoku.

public class SudokuSolverEngine {

   public static void main(String[] args) throws Exception{
      // Here I have called my class `MySudokuBoard` if you named your class
      // differently, modify the line below to use your own class name
      SudokuBoard board = new SudokuBoard("fast-solve.sdk");
      System.out.println("Initial board");
      System.out.println(board);
      System.out.println();
      if(!board.isValid()){
         System.out.println("This board is invalid and cannot be solved.");
      }else if(board.isSolved()){
         System.out.println("The board is already solved.");
      }else{
         System.out.print("Solving board...");
         long start = System.currentTimeMillis();
         board.solve();
         long stop = System.currentTimeMillis();
         System.out.printf("SOLVED in %.3f seconds.\n", ((stop-start)/1000.0));
         System.out.println();
         System.out.println(board);
      }
   }
}

/*
 Initial board
 827154396
 965 27148
 3416 9752
          
          
 61897 435
 786235 14
 1547968 3
 23984    
 
 
 Solving board...SOLVED in 0.005 seconds.
 
 827154396
 965327148
 341689752
 472513689
 593468271
 618972435
 786235914
 154796823
 239841567
 
 */