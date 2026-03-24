import java.util.*;
public class tile {
  boolean bomb = false;
  int x = 0;
  int y = 0;
  String surround = "-";
  boolean clicked = false;
  String id = x +" " + y;
  
  public tile(int x, int y){
    this.x = x;    
    this.y = y;
    id = x + " " + y;
  }

  public void setBomb(){
    bomb = true;
  }
  public boolean isBomb(){
    return bomb;
  }
  public void click(ArrayList<ArrayList<tile>> grid){
    if(clicked) return;
    clicked = true;
    int counter = 0;
    if(!bomb){
      for(int i = x-1; i < x+2; i++){

        for(int o = y-1; o < y+2; o++){

          if(i >= 0 && o >= 0 && !(i==x && o==y) && i < grid.get(0).size() && o < grid.size()){

            if(grid.get(o).get(i).isBomb()){
              counter++;
            }
          }
        }
      }
      surround = "" + counter;
      
    }else{
      surround = "K";
    }
  }
  public int getSurround(){
    if(!surround.equals("K") && !surround.equals("-")){
      return Integer.parseInt(surround);
    } else {
      return -1;
    }
  }
  public String toString(){
      return surround;
  }
}