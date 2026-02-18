import java.security.AsymmetricKey;
import java.util.Scanner;

public class main {
    private player player1, player2;
    private Board board;
    private int numplayer = 0;

    public static void main(String[] args) {
        main game = new main();
        game.start();
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        player1 = takeplayerinfo(++numplayer);
        player2 = takeplayerinfo(++numplayer);
        while (player1.GetSymbol() == player2.GetSymbol()) {
            System.out.println("Both players cannot have the same symbol, please enter player 2 symbol again:");

            char symbol = sc.next().charAt(0);
            player2.SetSymbol(symbol);

        }
        board = new Board(player1.GetSymbol(), player2.GetSymbol());
        boolean player1turn = true;
        int status = Board.incomplete;
        while (status == Board.incomplete || status == Board.invalid) {
            board.print();
            // if (status != Board.incomplete) {
            //     board.print();
            // } else {
            //     board.print();
            // }
            if (player1turn) {
                // player 1 turn
                System.out.println("Player 1 Name:- " + player1.GetName() + "'s turn");
                int x;
                int y;
                try{
                    System.out.println("Enter x ");
                 x = sc.nextInt();
                System.out.println("Enter y ");
                 y = sc.nextInt();
                }catch(Exception e){
                    System.out.println("Invalid input, try again ATTENTION - DO NOT USE COMMA IN BETWEEN NUMBERS");
                    sc.nextLine();
                    continue;
                }
                status = board.move(player1.GetSymbol(), x, y);
                if (status == Board.invalid) {
                    System.out.println("Invalid move, try again");
                    continue;
                } 

            } else {
                // player 2 turn
                System.out.println("Player 2 Name:- " + player2.GetName());
                 int x;
                 int y;
                try{
                    System.out.println("Enter x ");
                 x = sc.nextInt();
                System.out.println("Enter y ");
                 y = sc.nextInt();
                }catch(Exception e){
                    System.out.println("Invalid input, try again ATTENTION - DO NOT USE COMMA IN BETWEEN NUMBERS");
                    sc.nextLine();
                    continue;
                }
                status = board.move(player2.GetSymbol(), x, y);
                if (status == Board.invalid) {
                    System.out.println("Invalid move, try again");
                    continue;
                } 
            }
            player1turn = !player1turn;
            board.print();
        }
        if (status == Board.player1wins) {
            System.out.println("Player 1 Name:- " + player1.GetName() + " wins");
        } else if (status == Board.player2wins) {
            System.out.println("Player 2 Name:- " + player2.GetName() + " wins");
        } else {
            System.out.println("Game is a draw");
        }
    }

    private player takeplayerinfo(int num) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter player " + num + " name:");
        String name = sc.nextLine();
        System.out.println("Enter player " + num + " symbol:");
        char symbol = sc.next().charAt(0);
        if(symbol == ' ' || symbol == '\n'){
            System.out.println("Symbol cannot be empty space, please enter again:");
            symbol = sc.next().charAt(0);
        }
        return new player(name, symbol);
    }
}
