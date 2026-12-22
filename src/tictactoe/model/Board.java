package tictactoe.model;

import java.util.Arrays;

public class Board {
    private int size;
    private Symbol[][] grid;
    private Symbol emptyCell;

    public Board(int size){
        this.size = size;
        emptyCell = new Symbol('_');
        grid = new Symbol[size][size];
        for(int i = 0; i<size; i++){
            Arrays.fill(grid[i], emptyCell);
        }
    }

    public boolean isCellEmpty(int row, int col){
        if(row < 0 || col < 0 || row >= size || col >= size) return false;
        return grid[row][col] == emptyCell;
    }

    public boolean placeMark(int row, int col, Symbol s){
        if(row < 0 || col < 0 || row >= size || col >= size) return false;
        if(!isCellEmpty(row, col)) return false;
        grid[row][col] = s;
        return true;
    }

    public Symbol getCell(int row, int col){
        if(row < 0 || col < 0 || row >= size || col >= size) return emptyCell;
        return grid[row][col];
    }

    public int getSize(){
        return size;
    }

    public Symbol getEmptyCell(){
        return emptyCell;
    }

    public void display(){
        System.out.println("\n ");
        for(int i=0; i<size; i++){
            System.out.print(i + " ");
        }
        System.out.println();
        for(int i=0; i<size; i++){
            System.out.print(i + " ");
            for(int j=0; j<size; j++){
                System.out.print(grid[i][j].getMark() + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
