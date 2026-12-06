
class Solution {
    public boolean isValidSudoku(char[][] board) {

        // Create sets to store seen numbers
        HashSet<String> rows = new HashSet<>();
        HashSet<String> cols = new HashSet<>();
        HashSet<String> boxes = new HashSet<>();

        // Traverse the Sudoku board
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                // Ignore empty cells
                if (board[i][j] == '.') {
                    continue;
                }

                char num = board[i][j];

                // Find the 3x3 box number
                int box = (i / 3) * 3 + (j / 3);

                // Create unique identifiers
                String rowKey = num + " in row " + i;
                String colKey = num + " in col " + j;
                String boxKey = num + " in box " + box;

                // Check duplicates
                if (rows.contains(rowKey) ||
                    cols.contains(colKey) ||
                    boxes.contains(boxKey)) {

                    return false;
                }

                // Store the current number
                rows.add(rowKey);
                cols.add(colKey);
                boxes.add(boxKey);
            }
        }

        return true;
    }
}
