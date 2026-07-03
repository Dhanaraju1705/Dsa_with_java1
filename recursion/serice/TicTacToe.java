package recursion.serice;

    import java.util.Scanner;

    public class TicTacToe {
        static char[][] board = {
                {'1', '2', '3'},
                {'4', '5', '6'},
                {'7', '8', '9'}
        };

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            char player = 'X';
            int moves = 0;

            while (true) {
                printBoard();

                System.out.println("Player " + player + ", enter position (1-9): ");
                int pos = sc.nextInt();

                if (!placeMark(pos, player)) {
                    System.out.println("Invalid move! Try again.");
                    continue;
                }

                moves++;

                if (checkWinner(player)) {
                    printBoard();
                    System.out.println("🎉 Player " + player + " wins!");
                    break;
                }

                if (moves == 9) {
                    printBoard();
                    System.out.println("🤝 It's a Draw!");
                    break;
                }

                player = (player == 'X') ? 'O' : 'X';
            }

            sc.close();
        }

        static void printBoard() {
            System.out.println();
            System.out.println(" " + board[0][0] + " | " + board[0][1] + " | " + board[0][2]);
            System.out.println("---+---+---");
            System.out.println(" " + board[1][0] + " | " + board[1][1] + " | " + board[1][2]);
            System.out.println("---+---+---");
            System.out.println(" " + board[2][0] + " | " + board[2][1] + " | " + board[2][2]);
            System.out.println();
        }

        static boolean placeMark(int pos, char player) {
            int row = (pos - 1) / 3;
            int col = (pos - 1) % 3;

            if (pos < 1 || pos > 9) {
                return false;
            }

            if (board[row][col] == 'X' || board[row][col] == 'O') {
                return false;
            }

            board[row][col] = player;
            return true;
        }

        static boolean checkWinner(char player) {

            // Rows
            for (int i = 0; i < 3; i++) {
                if (board[i][0] == player &&
                        board[i][1] == player &&
                        board[i][2] == player) {
                    return true;
                }
            }

            // Columns
            for (int i = 0; i < 3; i++) {
                if (board[0][i] == player &&
                        board[1][i] == player &&
                        board[2][i] == player) {
                    return true;
                }
            }

            // Diagonals
            if (board[0][0] == player &&
                    board[1][1] == player &&
                    board[2][2] == player) {
                return true;
            }

            if (board[0][2] == player &&
                    board[1][1] == player &&
                    board[2][0] == player) {
                return true;
            }

            return false;
        }
    }

