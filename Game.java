import java.util.*;
public class Game {
  public static void main(String[] args) {
    

    Scanner Xin = new Scanner(System.in);
    Scanner Yin = new Scanner(System.in);
    int x = 0;
    int y = 0;
    while(x<8){
      System.out.print("How many x values (length) would you like (8 minimum): ");
      x = Xin.nextInt();
    }
    while(y<8){
      System.out.println("How many y values (height) would you like (8 minimum): ");
      y= Yin.nextInt();
    }
    minesweeper game = new minesweeper(x, y);
    x=0;
    y=0;
    while(y<10){
      System.out.println("How many mine would you like (10 minimum): ");
      y= Yin.nextInt();
    }
    game.setMines(y);
    
    System.out.println(game);

    boolean gameloop = true;
    while(gameloop){
      while(true){
        System.out.print("Please enter the X value (left to right) of your choice: ");
        x = Xin.nextInt();
        System.out.print("Please enter the Y value (up to down) of your choice: ");
        y = Yin.nextInt();
        if(game.choice(x-1, y-1)){
          break;
        }
      }
      gameloop = !game.checkForWin();
      System.out.println(game);
    }

    System.out.println("Your game ended because of a " + game.winBy());
    if(game.winBy().equals("win")){
        System.out.println("Congratulations you beat minesweeper!");
    } else {
        System.out.println("Unfortunate, you chose a mine, better luck next time!");
    }
    
  }
}