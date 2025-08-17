import java.io.*;
import java.util.*;

class TicTacToe {
    static HashSet<Integer> ur_set = new HashSet<Integer>();
    static HashSet<Integer> com_set = new HashSet<Integer>();

    static char[][] g_board = {
            { ' ', '|', ' ', '|', ' ' },
            { '-', '|', '-', '|', '-' },
            { ' ', '|', ' ', '|', ' ' },
            { '-', '|', '-', '|', '-' },
            { ' ', '|', ' ', '|', ' ' },
    };

    public static void main(String args[]) {
        print_board();
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.print("Enter values from 1-9:");
            int user_pos = in.nextInt();
            while (ur_set.contains(user_pos) || com_set.contains(user_pos)) {
                System.out.println();
                System.out.print("Retry, enter values from 1-9:");
                user_pos = in.nextInt();
            }
            p_holder(user_pos, "you");
            String result = check_winner();
            if (result.length() > 0) {
                System.out.println(result);
                break;
            }

            int cpu_pos = gen_random();
            while (ur_set.contains(cpu_pos) || com_set.contains(cpu_pos)) {
                cpu_pos = gen_random();
            }
            p_holder(cpu_pos, "Computer");
            result = check_winner();
            if (result.length() > 0) {
                System.out.println(result);
                break;
            }

        }
    }

    static String check_winner() {
        HashSet<Integer> r1 = new HashSet<Integer>();
        r1.add(1);
        r1.add(2);
        r1.add(3);
        HashSet<Integer> r2 = new HashSet<Integer>();
        r2.add(4);
        r2.add(5);
        r2.add(6);
        HashSet<Integer> r3 = new HashSet<Integer>();
        r3.add(7);
        r3.add(8);
        r3.add(9);
        HashSet<Integer> c1 = new HashSet<Integer>();
        c1.add(1);
        c1.add(4);
        c1.add(7);
        HashSet<Integer> c2 = new HashSet<Integer>();
        c2.add(2);
        c2.add(5);
        c2.add(8);
        HashSet<Integer> c3 = new HashSet<Integer>();
        c3.add(3);
        c3.add(6);
        c3.add(9);
        HashSet<Integer> d1 = new HashSet<Integer>();
        d1.add(1);
        d1.add(5);
        d1.add(9);
        HashSet<Integer> d2 = new HashSet<Integer>();
        d2.add(3);
        d2.add(5);
        d2.add(7);
        HashSet<HashSet> set = new HashSet<HashSet>();
        set.add(r1);
        set.add(r2);
        set.add(r3);
        set.add(c1);
        set.add(c2);
        set.add(c3);
        set.add(d1);
        set.add(d2);

        for (HashSet c : set) {
            if (ur_set.containsAll(c))
                return "You Won";
            else if (com_set.containsAll(c))
                return "You Lost";
        }
        if (ur_set.size() + com_set.size() == 9)
            return "Draw";
        return "";
    }

    static int gen_random() {
        int max = 9;
        int min = 1;
        int range = max - min + 1;
        int result = (int) (Math.random() * range) + min;
        return result;

    }

    static void print_board() {
        for (int r = 0; r < g_board.length; r++) {
            for (int c = 0; c < g_board[0].length; c++) {
                System.out.print(g_board[r][c]);
            }
            System.out.println();
        }
    }

    static void p_holder(int pos, String user) {
        char syb = 'X';
        if (user.equals("you")) {
            syb = 'X';
            ur_set.add(pos);

        } else if (user.equals("Computer")) {
            syb = 'O';
            com_set.add(pos);
        }
        switch (pos) {
            case 1:
                g_board[0][0] = syb;
                break;
            case 2:
                g_board[0][2] = syb;
                break;
            case 3:
                g_board[0][4] = syb;
                break;
            case 4:
                g_board[2][0] = syb;
                break;
            case 5:
                g_board[2][2] = syb;
                break;
            case 6:
                g_board[2][4] = syb;
                break;
            case 7:
                g_board[4][0] = syb;
                break;
            case 8:
                g_board[4][2] = syb;
                break;
            case 9:
                g_board[4][4] = syb;
                break;
            default:
                System.out.println("invalid Input");

        }
        print_board();
    }

    // Return current board as a 1D array (for server JSON)
    public static String getBoardJSON() {
        // flatten char[][] to 1D string array
        char[] flat = new char[9];
        flat[0] = g_board[0][0];
        flat[1] = g_board[0][2];
        flat[2] = g_board[0][4];
        flat[3] = g_board[2][0];
        flat[4] = g_board[2][2];
        flat[5] = g_board[2][4];
        flat[6] = g_board[4][0];
        flat[7] = g_board[4][2];
        flat[8] = g_board[4][4];

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < flat.length; i++) {
            sb.append("\"").append(flat[i]).append("\"");
            if (i != flat.length - 1)
                sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }

    // Make a move without printing (for server)
    public static String move(int pos, String user) {
        // Reuse your existing p_holder logic
        char syb = 'X';
        if (user.equals("you")) {
            syb = 'X';
            ur_set.add(pos);
        } else if (user.equals("Computer")) {
            syb = 'O';
            com_set.add(pos);
        }
        switch (pos) {
            case 1:
                g_board[0][0] = syb;
                break;
            case 2:
                g_board[0][2] = syb;
                break;
            case 3:
                g_board[0][4] = syb;
                break;
            case 4:
                g_board[2][0] = syb;
                break;
            case 5:
                g_board[2][2] = syb;
                break;
            case 6:
                g_board[2][4] = syb;
                break;
            case 7:
                g_board[4][0] = syb;
                break;
            case 8:
                g_board[4][2] = syb;
                break;
            case 9:
                g_board[4][4] = syb;
                break;
            default:
                return "Invalid move";
        }

        return check_winner().isEmpty() ? "OK" : check_winner();
    }

}
