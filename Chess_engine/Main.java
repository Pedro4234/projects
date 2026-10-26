import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        Board B1 = new Board();
        B1.print();
        System.out.println("Write [q] to quit ot input a move e.g. e2e4");
        String userInput = reader.nextLine();
        //while (!userInput.equals("q")) {
            // if valid input
            B1.MovePiece(userInput);
            B1.print();

        //}
        
        /*
        B1.print();
        B1.loadFen("rnbqkbnr/pppppppp/8/8/4P3/8/PPPP1PPP/RNBQKBNR b KQkq - 0 1");
        B1.print();
        */


    }
}
