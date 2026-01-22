import java.util.Scanner;

public class TicTacToeGame {
    //пам'ять та змінни (Данилов)
    static Scanner scanner = new Scanner(System.in);
    static char[][] board;
    static int boardSize = 3;
    static int roundsToWin = 3;

    static String playerX = "Гравець X";
    static String player0 = "Гравець 0";

    public static void main(String[] args) {
        //головне меню та навігація (Максим)
        boolean work = true;

        while (work) {
            System.out.println("\n========= ГОЛОВНЕ МЕНЮ =========");
            System.out.println("1. Почати турнір (до " + roundsToWin + " перемог)");
            System.out.println("2. Налаштування (Ніки та Раунди)");
            System.out.println("3. Вихід");
            System.out.print("Оберіть пункт: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    startTournament();
                    break;
                case 2:
                    setupSettings();
                    break;
                case 3:
                    System.out.println("Дякуємо за гру! Вихід");
                    work = false;
                    break;
                default:
                    System.out.println("Помилка! Оберіть пункт від 1 до 3.");
            }
        }
    }

    // налаштування та ніки (Максим)
    public static void setupSettings() {
        System.out.print("Введіть нік для гравця X: ");
        playerX = scanner.nextLine();

        System.out.print("Введіть нік для гравця 0: ");
        player0 = scanner.nextLine();

        System.out.print("Скільки перемог потрібно для виграшу (2-5): ");
        int input = scanner.nextInt();
        scanner.nextLine();

        if (input >= 2 && input <= 5) {
            roundsToWin = input;
            System.out.println("Налаштування збережено!");
        } else {
            System.out.println("Некоректна кількість раундів! Залишено: " + roundsToWin);
        }
        System.out.println("Гравці: " + playerX + " VS " + player0);
    }

    // керування турніром (Олексій)
    public static void startTournament() {
        int scoreX = 0;
        int score0 = 0;
        int roundCounter = 1;

        while (scoreX < roundsToWin && score0 < roundsToWin) {
            System.out.println("\n--- РАУНД №" + roundCounter + " ---");
            char winnerMark = playRound();

            if (winnerMark == 'X') {
                scoreX++;
                System.out.println("Раунд виграв " + playerX + "!");
            } else if (winnerMark == '0') {
                score0++;
                System.out.println("Раунд виграв " + player0 + "!");
            } else {
                System.out.println("Нічия!");
            }

            System.out.printf("РАХУНОК: %s [%d] : [%d] %s\n", playerX, scoreX, score0, player0);
            roundCounter++;
        }

        System.out.println("\n🏆 ТУРНІР ЗАВЕРШЕНО!");
        String champion = (scoreX >= roundsToWin) ? playerX : player0;
        System.out.println("ЧЕМПІОН: " + champion);
    }

    //логіка ходів (Олексій + Максим)
    public static char playRound() {
        initBoard();
        char currentMark = 'X';

        while (true) {
            printBoard();
            String currentName = (currentMark == 'X') ? playerX : player0;
            makeMove(currentMark, currentName);

            if (checkWin(currentMark)) {
                printBoard();
                return currentMark;
            }
            if (isBoardFull()) {
                printBoard();
                return 'D';
            }

            currentMark = (currentMark == 'X') ? '0' : 'X';
        }
    }

    //взаємодія з ніками (Максим)
    public static void makeMove(char mark, String name) {
        int row, col;
        while (true) {
            System.out.print(name + " (" + mark + "), твій хід (ряд і стовпчик 1-3): ");
            if (scanner.hasNextInt()) {
                row = scanner.nextInt() - 1;
                col = scanner.nextInt() - 1;
                scanner.nextLine();

                if (row >= 0 && row < boardSize && col >= 0 && col < boardSize && board[row][col] == ' ') {
                    board[row][col] = mark;
                    break;
                }
            } else {
                scanner.nextLine();
            }
            System.out.println("Помилка! Клітинка зайнята або невірні координати.");
        }
    }

    //алгоритми (Данилов)
    public static void initBoard() {
        board = new char[boardSize][boardSize];
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) board[i][j] = ' ';
        }
    }

    // велике поле з межами (Данилов)
    public static void printBoard() {
        System.out.println("\n     1     2     3  ");
        System.out.println("  +-----+-----+-----+");
        for (int i = 0; i < boardSize; i++) {
            System.out.print((i + 1) + " |");
            for (int j = 0; j < boardSize; j++) {
                System.out.print("  " + board[i][j] + "  |"); // збільшена клітинка
            }
            System.out.println("\n  +-----+-----+-----+"); //  межа
        }
    }

    public static boolean checkWin(char mark) {
        for (int i = 0; i < boardSize; i++) {
            boolean rowWin = true, colWin = true;
            for (int j = 0; j < boardSize; j++) {
                if (board[i][j] != mark) rowWin = false;
                if (board[j][i] != mark) colWin = false;
            }
            if (rowWin || colWin) return true;
        }
        boolean d1 = true, d2 = true;
        for (int i = 0; i < boardSize; i++) {
            if (board[i][i] != mark) d1 = false;
            if (board[i][boardSize - 1 - i] != mark) d2 = false;
        }
        return d1 || d2;
    }

    public static boolean isBoardFull() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (board[i][j] == ' ') return false;
            }
        }
        return true;
    }
}