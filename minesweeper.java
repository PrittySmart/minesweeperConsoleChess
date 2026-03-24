import java.util.*;
import java.lang.*;
public class minesweeper {
  int height = 8;
  int width = 8;
  int mines = 10;
  static int MIN_MINES = 10;
  static int MIN_HEIGHT_WIDTH = 8;
  String end = "";
  ArrayList<ArrayList<tile>> grid = new ArrayList<>();
  
  public minesweeper(){
    for(int row = 0; row < MIN_HEIGHT_WIDTH; row++){
      grid.add(row, new ArrayList<tile>());
      for(int col = 0; col < MIN_HEIGHT_WIDTH; col++){
          grid.get(row).add(col, new tile(col, row)); 
      }
    }
  }

  public minesweeper(int x, int y){
    height = y;
    width = x;
    for(int row = 0; row < height; row++){
      grid.add(row, new ArrayList<tile>());
      for(int col = 0; col < width; col++){
          grid.get(row).add(col, new tile(col, row)); 
      }
    }
  }

  public void setMines(int mines){
    this.mines = mines;
    int[][] mineSpots = new int[mines][2];
    for(int i = 0; i < mines; i++){
      int x = (int)(Math.random() * width);
      int y = (int)(Math.random() * height);
      mineSpots[i][0] = x;
      mineSpots[i][1] = y;
    }
    mineSpots = checkForDupe(mineSpots);
    for(int i = 0; i < mineSpots.length; i++){
      grid.get(mineSpots[i][1]).get(mineSpots[i][0]).setBomb();
    }
  }

  private int[][] checkForDupe(int[][] list){
    for(int i =0; i < list.length; i++){
      
      for(int o = i+1; o < list.length; o++){
        
        if(list[i][0] == list[o][0] && list[i][1] == list[o][1]){
            
          while(list[i][0] == list[o][0] && list[i][1] == list[o][1]){

              int x = (int)(Math.random()* width);
              int y = (int)(Math.random()* height);

              list[o][0] = x;
              list[o][1] = y;
              
            }
        } 
      }
    }
    return list;
  }

  public boolean choice(int x, int y){
     if(x < width && y < height && x >= 0 && y >= 0){
       grid.get(y).get(x).click(grid);
       if(grid.get(y).get(x).getSurround() == 0){
         for(int i = x-1; i < x+2; i++){
          for(int o = y-1; o < y+2; o++){
            if(o > -1 && i > -1 && o < grid.size() && i < grid.get(0).size())
              if(!grid.get(o).get(i).clicked)
                choice(i, o);
              
            }
         }
       }
       return true;
     }
    return false;
  }
  public boolean checkForWin(){
    int counter = 0;
    boolean exit = false;
    for(ArrayList<tile> outer : grid){
      for(tile item : outer){
          if(item.toString().equals("-")) {
              
              counter++;
          } else if(item.toString().equals("K")){
              end = "mine";
              
              return true;
          }
      }
    }
    if(counter != mines){
        exit = false;
    } else {
        
        end = "win";
        exit = true;
    }
    return exit;
  }
  
  public String winBy(){
      return end;
  }
  
  public String toString(){
    String grids = "";
    for(int i = 0; i < grid.size(); i++){
      for(int o = 0; o < grid.get(0).size(); o++){
        grids += "|" + grid.get(i).get(o);
      }
      grids += "|\n";
    }
    return grids;
  }
}