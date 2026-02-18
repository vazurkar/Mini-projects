public class Board {
    private char board [][];
    private int boardsize=3;
    private char p1symbol,p2symbol;
    private int count;
    private static final char empty=' ';
    public static final int player1wins=1;
    public static final int player2wins=2;
    public static final int draw=3;
    public static final int incomplete=4;
    public static final int invalid=5;

    public Board(char p1symbol, char p2symbol){
        board = new char [boardsize][boardsize];
        for(int i=0;i<boardsize;i++){
            for(int j=0;j<boardsize;j++){
                board[i][j]=' ';
            }
        }
        if(p1symbol != p2symbol && p1symbol != empty && p2symbol != empty){
            this.p1symbol = p1symbol;
            this.p2symbol = p2symbol;
        }
    }
    public int move(char symbol,int x,int y){
        
        if(x<0 || x>=boardsize || y<0 || y>=boardsize ||board[x][y] != empty){
            return invalid;
        }
        board[x][y]= symbol;
        count++;
        // check for win

        // check for row
        if(board[x][0] == board[x][1] && board[x][0] == board[x][2]){
            return symbol == p1symbol ? player1wins : player2wins;
        }
        // check for column
        if(board[0][y] == board[1][y] && board[0][y] == board[2][y]){
            return symbol == p1symbol ? player1wins : player2wins;
        }
        // check for diagonal
        if(x==y && board[0][0] == board[1][1] && board[0][0] == board[2][2]){
            return symbol == p1symbol ? player1wins : player2wins;
        }
        if(x+y==boardsize-1 && board[0][boardsize-1] == board[1][boardsize-2] && board[0][boardsize-1] == board[2][boardsize-3]){
            return symbol == p1symbol ? player1wins : player2wins;
        }
        if(count==boardsize*boardsize){
            return draw;
        }
        return incomplete;
    }

    public void print(){
        System.out.println("--------------------");
        for(int i=0;i<boardsize;i++){
            for(int j=0;j<boardsize;j++){
                System.out.print(" | "+board[i][j]+" | ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("--------------------");
    }
}
