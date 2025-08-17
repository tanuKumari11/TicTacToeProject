import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.Random;

public class TicTacToeServer {
    static char[] board = { ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ' };
    private static Random random = new Random();

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(9000), 0);
        server.createContext("/", new TicTacToeHandler());
        server.setExecutor(null);
        server.start();
        System.out.println("✅ Server started at http://localhost:8000");
    }

    static class TicTacToeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String query = exchange.getRequestURI().getQuery();

            // ✅ Restart game
            if (query != null && query.equals("reset=true")) {
                for (int i = 0; i < 9; i++) {
                    board[i] = ' ';
                }
            }

            // ✅ Player move
            else if (query != null && query.startsWith("move=")) {
                int move = Integer.parseInt(query.substring(5));
                if (board[move] == ' ' && !isGameOver()) {
                    board[move] = 'X';
                    if (!isGameOver()) {
                        computerMove();
                    }
                }
            }

            String response = generateHTMLBoard();
            exchange.sendResponseHeaders(200, response.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }

    private static void computerMove() {
        int move;
        do {
            move = random.nextInt(9);
        } while (board[move] != ' ');
        board[move] = 'O';
    }

    private static String generateHTMLBoard() {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>");
        html.append("<html><head><title>Tic Tac Toe</title>");
        html.append("<style>");
        html.append("body {font-family: 'Segoe UI', Arial, sans-serif; text-align: center;");
        html.append("background: linear-gradient(135deg, #667eea, #764ba2); margin: 0; padding: 20px; color: white;}");
        html.append("h1 {font-size: 2.8em; margin-bottom: 10px; text-shadow: 2px 2px 4px #00000055;}");
        html.append(
                ".board {display: grid; grid-template-columns: repeat(3, 120px); gap: 12px; justify-content: center; margin: 30px auto;}");
        html.append(".cell {width: 120px; height: 120px; font-size: 42px; font-weight: bold;");
        html.append("display: flex; align-items: center; justify-content: center; border-radius: 15px;");
        html.append("background: #ffffffdd; border: 3px solid #222; cursor: pointer; transition: all 0.3s ease;}");
        html.append(".cell:hover {background: #ffeaa7; transform: scale(1.08);}");
        html.append(".disabled {pointer-events: none; background: #bbb; color: #444;}");
        html.append(".winner {font-size: 2em; margin-top: 20px; padding: 10px;}");
        html.append("button {padding: 12px 24px; font-size: 18px; border: none; border-radius: 8px;");
        html.append("cursor: pointer; background: #ff7675; color: white; font-weight: bold; transition: 0.3s;}");
        html.append("button:hover {background: #d63031; transform: scale(1.05);}");
        html.append("</style></head><body>");
        html.append("<h1>🎮 Tic Tac Toe (You vs Computer)</h1>");

        String winner = checkWinner();
        if (winner != null) {
            html.append("<div class='winner'>" + winner + "</div>");
            html.append("<a href='/?reset=true'><button>🔄 Restart Game</button></a>");
        }

        html.append("<div class='board'>");
        for (int i = 0; i < 9; i++) {
            String cellClass = (winner != null) ? "cell disabled" : "cell";
            html.append("<div class='" + cellClass + "' onclick=\"window.location='/?move=" + i + "'\">");
            html.append(board[i]);
            html.append("</div>");
        }
        html.append("</div>");

        html.append("</body></html>");
        return html.toString();
    }

    private static boolean isGameOver() {
        return checkWinner() != null;
    }

    private static String checkWinner() {
        int[][] wins = {
                { 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 },
                { 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 },
                { 0, 4, 8 }, { 2, 4, 6 }
        };

        for (int[] w : wins) {
            if (board[w[0]] != ' ' && board[w[0]] == board[w[1]] && board[w[1]] == board[w[2]]) {
                return (board[w[0]] == 'X') ? "✅ You Win! 🎉" : "💻 Computer Wins! 🤖";
            }
        }

        boolean full = true;
        for (char c : board) {
            if (c == ' ')
                full = false;
        }
        if (full)
            return "🤝 It's a Draw!";

        return null;
    }
}
