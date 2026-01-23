import java.util.Scanner;
import java.util.Random;

public class TicTacToeGame {
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    static char[][] board;
    static int roundsToWin = 3;

    static String playerX = "Гравець X";
    static String player0 = "Гравець 0";
    static boolean vsBot = false;
    static int difficulty = 1; // 1-Легко, 2-Важко, 3-Ultima

    static String colorX = "\u001B[0m";
    static String color0 = "\u001B[0m";

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String BLUE = "\u001B[34m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String PINK = "\u001B[35m";

    public static void main(String[] args) {
        boolean work = true;
        while (work) {
            System.out.println("\n========= ГОЛОВНЕ МЕНЮ =========");
            System.out.println("1. Почати турнір (до " + roundsToWin + " перемог)");
            System.out.println("2. Налаштування (Режим, Складність, Кольори, Бот)");
            System.out.println("3. Вихід");
            System.out.print("Оберіть пункт: ");

            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1: startTournament(); break;
                    case 2: setupSettings(); break;
                    case 3: work = false; break;
                    default: System.out.println("Оберіть від 1 до 3!");
                }
            } else { scanner.nextLine(); }
        }
    }

    public static void setupSettings() {
        System.out.println("\nРЕЖИМ ГРИ ");
        System.out.println("1. Гравець проти Гравця | 2. Гравець проти Бота");
        vsBot = (scanner.nextInt() == 2);
        scanner.nextLine();

        if (vsBot) {
            System.out.println("\n--- СКЛАДНІСТЬ БОТА ---");
            System.out.println("1. Легко ");
            System.out.println("2. Важко ");
            System.out.println("3. 中国 ");
            difficulty = scanner.nextInt();
            scanner.nextLine();
        }

        System.out.print("Нік для X: ");
        playerX = scanner.nextLine();
        colorX = chooseColor("X");

        if (!vsBot) {
            System.out.print("Нік для 0: ");
            player0 = scanner.nextLine();
        } else {
            player0 = (difficulty == 3) ? "Китаєць" : "Слава Україні";
        }
        color0 = chooseColor("0");
    }

    private static String chooseColor(String mark) {
        System.out.println("Колір для " + mark + " (1.Червоний, 2.Синій, 3.Зелений, 4.Жовтий, 5.Рожевий):");
        int c = (scanner.hasNextInt()) ? scanner.nextInt() : 0;
        scanner.nextLine();
        switch (c) {
            case 1: return RED; case 2: return BLUE; case 3: return GREEN;
            case 4: return YELLOW; case 5: return PINK; default: return RESET;
        }
    }

    public static void startTournament() {
        int scoreX = 0, score0 = 0;
        while (scoreX < roundsToWin && score0 < roundsToWin) {
            char winner = playRound();
            if (winner == 'X') scoreX++;
            else if (winner == '0') score0++;
            System.out.printf("\nРАХУНОК: %s [%d] : [%d] %s\n", playerX, scoreX, score0, player0);
        }
        System.out.println("\n🏆 ТУРНІР ЗАВЕРШЕНО! Переміг: " + (scoreX >= roundsToWin ? playerX : player0));
    }

    public static char playRound() {
        initBoard();
        char currentMark = 'X';
        while (true) {
            printBoard();
            if (vsBot && currentMark == '0') {
                makeBotMove();
            } else {
                makeMove(currentMark, (currentMark == 'X' ? playerX : player0));
            }

            if (checkWin(currentMark)) { printBoard(); return currentMark; }
            if (isBoardFull()) { printBoard(); return 'D'; }
            currentMark = (currentMark == 'X') ? '0' : 'X';
        }
    }

    public static void makeBotMove() {
        System.out.println("\n" + player0 + " думає...");
        try { Thread.sleep(800); } catch (Exception e) {}

        // Китай
        if (difficulty == 3) {
            System.out.println("Бот: '\n" + "我厌倦了循规蹈矩。...'");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == ' ') board[i][j] = '0';
                }
            }
            return;
        }

        //  ВАЖКО
        if (difficulty == 2) {
            if (tryWinOrBlock('0')) return;
            if (tryWinOrBlock('X')) return;
        }

        //  ЛЕГКО
        int r, c;
        do {
            r = random.nextInt(3);
            c = random.nextInt(3);
        } while (board[r][c] != ' ');
        board[r][c] = '0';
    }

    private static boolean tryWinOrBlock(char mark) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = mark;
                    if (checkWin(mark)) {
                        board[i][j] = '0';
                        return true;
                    }
                    board[i][j] = ' ';
                }
            }
        }
        return false;
    }

    public static void makeMove(char mark, String name) {
        int r, c;
        while (true) {
            System.out.print(name + " (" + mark + "), хід (ряд і стовпчик): ");
            if (scanner.hasNextInt()) {
                r = scanner.nextInt() - 1;
                c = scanner.nextInt() - 1;
                scanner.nextLine();
                if (r >= 0 && r < 3 && c >= 0 && c < 3 && board[r][c] == ' ') {
                    board[r][c] = mark;
                    break;
                }
            } else { scanner.nextLine(); }
            System.out.println("Помилка! Клітинка зайнята або невірні дані.");
        }
    }

    public static void initBoard() {
        board = new char[3][3];
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) board[i][j] = ' ';
    }

    public static void printBoard() {
        System.out.println("\n        1     2     3  ");
        System.out.println("     ╔═════╦═════╦═════╗");
        for (int i = 0; i < 3; i++) {
            System.out.print("  " + (i + 1) + "  ║");
            for (int j = 0; j < 3; j++) {
                char s = board[i][j];
                String col = (s == 'X') ? colorX : (s == '0' ? color0 : RESET);
                System.out.print("  " + col + s + RESET + "  ║");
            }
            System.out.println();
            if (i < 2) System.out.println("     ╠═════╬═════╬═════╣");
        }
        System.out.println("     ╚═════╩═════╩═════╝");
    }

    public static boolean checkWin(char mark) {
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == mark && board[i][1] == mark && board[i][2] == mark) ||
                    (board[0][i] == mark && board[1][i] == mark && board[2][i] == mark)) return true;
        }
        return (board[0][0] == mark && board[1][1] == mark && board[2][2] == mark) ||
                (board[0][2] == mark && board[1][1] == mark && board[2][0] == mark);
    }

    public static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) if (board[i][j] == ' ') return false;
        }
        return true;
    }
}