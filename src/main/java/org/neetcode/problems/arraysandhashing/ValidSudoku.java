package org.neetcode.problems.arraysandhashing;

import java.util.HashSet;
import java.util.Set;

public class ValidSudoku {
    public static boolean isValidSudoku(char[][] board) {
        // variables
        Set<Character>[] rows = new HashSet[9];
        Set<Character>[] cols = new HashSet[9];
        Set<Character>[] squares = new HashSet[9];

        // initialization
        for (int i = 0; i < rows.length; i++)
            rows[i] = new HashSet<>();
        for (int i = 0; i < cols.length; i++)
            cols[i] = new HashSet<>();
        for (int i = 0; i < squares.length; i++)
            squares[i] = new HashSet<>();

        // fill hashsets
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == '.') {
                    continue;
                }

                Set<Character> squareSet = squares[((i / 3) * 3 + (j / 3))];

                if (rows[i].contains(board[i][j]) || cols[j].contains(board[i][j]) || squareSet.contains(board[i][j])) {
                    System.err.println("Rows : " +  i + " cols : " + j);
                    return false;
                }

                rows[i].add(board[i][j]);
                cols[j].add(board[i][j]);
                squareSet.add(board[i][j]);

            }
        }

        // if no duplicates return
        return true;
    }
}
