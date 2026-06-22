package ec.edu.espoch.englishcrosswordgenerator.model;

public class CrosswordBoard {

    private CrosswordCell[][] cells;
    private int rows;
    private int columns;

    public CrosswordBoard() {
        this.rows = 15;
        this.columns = 15;
        initializeBoard();
    }

    public CrosswordBoard(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        initializeBoard();
    }

    private void initializeBoard() {
        cells = new CrosswordCell[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                cells[i][j] = new CrosswordCell();
            }
        }
    }

    public void placeWord(WordPlacement placement) {
        if (placement == null || placement.getWord() == null) {
            return;
        }

        String word = placement.getWord().getWord().toUpperCase();
        int row = placement.getRow();
        int column = placement.getColumn();

        for (int i = 0; i < word.length(); i++) {
            int currentRow = row;
            int currentColumn = column;

            if (placement.getDirection() == Direction.HORIZONTAL) {
                currentColumn = column + i;
            } else {
                currentRow = row + i;
            }

            if (isInside(currentRow, currentColumn)) {
                cells[currentRow][currentColumn].setLetter(word.charAt(i));
                cells[currentRow][currentColumn].setBlocked(false);
                cells[currentRow][currentColumn].setEditable(true);

                if (i == 0) {
                    cells[currentRow][currentColumn].setNumber(placement.getClueNumber());
                }
            }
        }
    }

    public boolean isInside(int row, int column) {
        return row >= 0 && row < rows && column >= 0 && column < columns;
    }

    public void clearBoard() {
        initializeBoard();
    }

    public CrosswordCell[][] getCells() {
        return cells;
    }

    public void setCells(CrosswordCell[][] cells) {
        this.cells = cells;
    }

    public CrosswordCell getCell(int row, int column) {
        if (isInside(row, column)) {
            return cells[row][column];
        }
        return null;
    }

    public void setCell(int row, int column, CrosswordCell cell) {
        if (isInside(row, column)) {
            cells[row][column] = cell;
        }
    }

    public int getRows() {
        return rows;
    }

    public void setRows(int rows) {
        this.rows = rows;
        initializeBoard();
    }

    public int getColumns() {
        return columns;
    }

    public void setColumns(int columns) {
        this.columns = columns;
        initializeBoard();
    }
}