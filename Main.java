import java.util.Scanner;
import java.util.InputMismatchException;
public class Main{
    public static void main(String[] args){
        char[][] board=new char[3][3];
        //initially all empty spaces
        for(int row=0;row<board.length;row++){
            for(int col=0;col<board[row].length;col++){
                board[row][col]=' ';
            }
        }
        char player='X';
        boolean gameOver=false;
        Scanner scanner=new Scanner(System.in);

        //trach the number of moves to check for draw
        int moves=0; 

        //making moves
        while(!gameOver){
            printBoard(board);
            System.out.println("Player "+player+"enter row and column(e.g., 0 1): ");
            int row=-1;
            int col=-1;
            boolean validCoords=false;
            //input validation
            while(!validCoords){
                try{
                    row=scanner.nextInt();
                    col=scanner.nextInt();
                    if(row>=0 && row<3 && col>=0 && col<3){
                        validCoords=true;
                    }
                    else{
                        System.out.println("Invalid coordinates. Try again!");
                    }
                }
                catch(InputMismatchException e){
                    System.out.println("Invalid Input. Please enter 2 numbers for row and columns. Try again!");
                    scanner.next();
                    continue;
                }
            }
            
            if(board[row][col]==' '){
                //place the element
                board[row][col]=player;
                moves++;
                gameOver=haveWon(board, player);
                if(gameOver){
                    System.out.println("player "+player+" has won!");
                }
                else if(moves==9){
                    //checks for draw
                    gameOver=true;
                    System.out.println("It's a draw!");
                }
                else{
                    player=(player=='X')?'O':'X';
                }
            }
            else{
                System.out.println("Invalid Move. Spot is already taken. Try again!");
            }
        }
        printBoard(board);
        scanner.close();
    }
    public static void printBoard(char[][] board){
        for(int r=0;r<board.length;r++){
            for(int c=0;c<board[r].length;c++){
                System.out.print(board[r][c]+" | ");
            }
            System.out.println();
        }
    }

    public static boolean haveWon(char[][]board, char player){
        //check the rows
        for(int row=0;row<board.length;row++){
            if(board[row][0]==player && board[row][1]==player && board[row][2]==player){
                return true;
            }
        }

        //check for col
        for(int col=0;col<board[0].length;col++){
            if(board[0][col]==player && board[1][col]==player && board[2][col]==player){
                return true;
            }
        }

        //check for diagonals
        if(board[0][0]==player && board[1][1]==player && board[2][2]==player){
            return true;
        }
        if(board[0][2]==player && board[1][1]==player && board[2][0]==player){
            return true;
        }
        return false;
    }
}