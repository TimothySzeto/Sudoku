// Your name here
// CS 143
// HW Title and Core Topics: HW #1: Sudoku #1 (Board Setup)
//
// This program will have a 2D Array as its field, a method to return sudoku board and the constuctor  
// to read input from a file and store information of the sudoku board into the 2D Array.
// pre: and post: comments before each method in your class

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
}