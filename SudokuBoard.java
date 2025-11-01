// My name: Timothy Szeto
// CS 143
// HW Core Topics: Sudoku #3 (solve)
//
// This program will have a 2D Array as its field, a method to return sudoku board and the constuctor  
// to read input from a file and store information of the sudoku board into the 2D Array.
// It will also have a method isValid to test if the sudoku is valid or not and have a mothod isSolved
// to see if the sudoku is solved.
// Now, it has a recursive solve method to solve the sudoku.

import java.util.*;
import java.io.*;

public class SudokuBoard {

   int[][] data = new int[9][9];
   
   //pre: none
   //post: the information of the file will be store into 2D array "data"
   public SudokuBoard(String str) throws Exception{
      Scanner input = new Scanner(new File(str));
      int i = 0;
      while(input.hasNextLine()){
         String line = input.nextLine();
         for(int j = 0; j < 9; j++){
            char character = line.charAt(j);
            if(character == '.'){
               data[i][j] = 0;
            }else{
               data[i][j] = character - '0';
            }
         }
         i++;
      }
   }

   //pre: none
   //post: return a string of the sudoku board 
   public String toString(){
      String str="";
      for(int i = 0; i < 9; i++){
         for(int j = 0; j < 9; j++){
            if(data[i][j] == 0){
               str += ' ';
            }else{
               str += data[i][j];
            }
         }
         str += "\n";
      }
      return str;
   }
   
   //pre: none.
   //post: return ture if the 2D array only contains numbers 0-9, and each row, column
   //and mini square only contains number from one to nine one time.
   public boolean isValid(){
      if(validData() && checkRows() && checkColumns() && checkSquares()){
         return true;
      }else{
         return false;
      }
   }
   
   //pre: none
   //post: return false if the data contains something other than number 0-9. Otherwise return true.
   private boolean validData(){
      Set<Integer> standardset = new HashSet<Integer>();
      for(int i = 0; i<10; i++){
         standardset.add(i);
      }
      Set<Integer> set = new HashSet<Integer>();
      for(int i = 0; i<9; i++){
         for(int j = 0; j<9; j++){
            set.add(data[i][j]);
         }
      }
      return standardset.containsAll(set);
   }
   
   //pre: none
   //post: return true if each row only contains number 0-9 for one time.
   private boolean checkRows(){
      for(int i = 0; i<9; i++){
         Set<Integer> set = new HashSet<Integer>();
         for(int j = 0; j<9; j++){
            if(set.contains(data[i][j]) && data[i][j] != 0){
               return false;
            }else{
               set.add(data[i][j]);
            }
         }
      }
      return true;
   }
   
   //pre: none
   //post: return true if each column only contains number 0-9 for one time.
   private boolean checkColumns(){
      for(int j = 0; j<9; j++){
         Set<Integer> set = new HashSet<Integer>();
         for(int i = 0; i<9; i++){
            if(set.contains(data[i][j]) && data[i][j] != 0){
               return false;
            }else{
               set.add(data[i][j]);
            }
         }
      }
      return true;
   }
   
   //pre: none
   //post: return true if each mini square only contains number 0-9 for one time.
   private boolean checkSquares(){
      for(int i = 1; i<=9; i++){
         int[][] minisquare = new int[3][3];
         minisquare = miniSquare(i);
         Set<Integer> set = new HashSet<Integer>();
         for(int[] array: minisquare){
            for(int num: array){
               if(set.contains(num) && num != 0){
                  return false;
               }else{
                  set.add(num);
               }
            }
         }
      }
      return true;
   }
   
   //pre: none
   //post: return the mini square which the spot represents
   private int[][] miniSquare(int spot) {
      int[][] mini = new int[3][3];
      for(int r = 0; r < 3; r++) {
         for(int c = 0; c < 3; c++) {
            // whoa - wild! This took me a solid hour to figure out (at least)
            // This translates between the "spot" in the 9x9 Sudoku board
            // and a new mini square of 3x3
            mini[r][c] = data[(spot - 1) / 3 * 3 + r][(spot - 1) % 3 * 3 + c];
         }
      }
      return mini;
   }
   
   /*
   //I think this method is more efficient and much more easier.
   public boolean isSolved(){
      for(int i = 0; i<9; i++){
         for(int j = 0; j<9; j++){
            if(data[i][j] == 0){
               return false;
            }
         }
      }
      return isValid();
   }
   */
   
   //pre: none
   //post: check if the sudoku is solved or not.If it is completed and valid, return true.
   public boolean isSolved(){
      if(isValid()){
         Map<Integer, Integer> map = new HashMap<Integer, Integer>();
         for(int i = 0; i<9; i++){
            for(int j = 0; j<9; j++){
               if(map.containsKey(data[i][j])){
                  int count = map.get(data[i][j]);
                  map.put(data[i][j], count+1);
               }else{
                  map.put(data[i][j], 1);
               }
            }
         }
         Set<Integer> set = new HashSet<Integer>(map.values());
         if(set.contains(9) && set.size()==1){
            return true;
         }else{
            return false;
         }
      }else{
         return false;
      }
   }
   
   //pre: none
   //post: return true if the board is solved, else return false.
   public boolean solve(){
      if(!isValid()){
         return false;
      }else if(isSolved()){
         return true;
      }else{
         for(int row = 0; row<9; row++){
            for(int col = 0; col<9; col++){
               if(data[row][col] == 0){
                  for(int i = 1; i<=9; i++){
                     data[row][col] = i;
                     if(solve()){
                        return true;
                     }
                  }
                  data[row][col] = 0;
                  return false;
               }
            }
         }
      }
      return false;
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