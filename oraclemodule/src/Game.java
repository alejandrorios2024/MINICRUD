public class Game { // El nombre de la clase es Game

    private static final int GRID_SIZE = 10;
    private boolean[][] grid;

    public Game() {
        grid = new boolean[GRID_SIZE][GRID_SIZE];
        initializePattern();
    }

    // Inicializa la cuadrícula con el patrón del "smiley" de la imagen.
    // Los índices están basados en observar la imagen (fila, columna).
    private void initializePattern() {
        // Filas superiores e inferiores del círculo
        grid[2][4] = grid[2][5] = true;
        grid[7][4] = grid[7][5] = true;

        // Filas medias del círculo
        grid[3][3] = grid[3][6] = true;
        grid[4][2] = grid[4][7] = true;
        grid[5][2] = grid[5][7] = true;
        grid[6][3] = grid[6][6] = true;

        // Ojos
        grid[4][4] = grid[4][5] = true;

        // Boca
        grid[6][4] = grid[6][5] = true;
    }

    // Calcula el siguiente estado de la cuadrícula.
    public void nextGeneration() {
        boolean[][] newGrid = new boolean[GRID_SIZE][GRID_SIZE];

        for (int r = 0; r < GRID_SIZE; r++) {
            for (int c = 0; c < GRID_SIZE; c++) {
                int liveNeighbors = countLiveNeighbors(r, c);
                boolean isAlive = grid[r][c];

                if (isAlive) {
                    // Reglas para células vivas
                    newGrid[r][c] = (liveNeighbors == 2 || liveNeighbors == 3);
                } else {
                    // Regla para células muertas
                    newGrid[r][c] = (liveNeighbors == 3);
                }
            }
        }
        grid = newGrid; // Actualiza la cuadrícula principal
    }

    // Cuenta los vecinos vivos de una célula específica.
    private int countLiveNeighbors(int row, int col) {
        int count = 0;
        // Itera a través de las 8 celdas vecinas (incluyendo diagonales)
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) { // No contar la propia célula
                    continue;
                }

                int neighborR = row + i;
                int neighborC = col + j;

                // Asegura que el vecino esté dentro de los límites de la cuadrícula
                if (neighborR >= 0 && neighborR < GRID_SIZE &&
                        neighborC >= 0 && neighborC < GRID_SIZE &&
                        grid[neighborR][neighborC]) {
                    count++;
                }
            }
        }
        return count;
    }

    // Imprime el estado actual de la cuadrícula.
    public void printGrid() {
        for (int r = 0; r < GRID_SIZE; r++) {
            for (int c = 0; c < GRID_SIZE; c++) {
                System.out.print(grid[r][c] ? "■ " : "□ "); // ■ para vivo, □ para muerto
            }
            System.out.println();
        }
        System.out.println("--------------------");
    }

    public static void main(String[] args) {
        // CORRECCIÓN AQUÍ: Debería ser 'Game' en lugar de 'GameOfLifeSimple'
        Game game = new Game();

        System.out.println("Generación 0:");
        game.printGrid();

        // Simula y muestra las próximas 5 generaciones
        for (int i = 1; i <= 5; i++) {
            game.nextGeneration();
            System.out.println("Generación " + i + ":");
            game.printGrid();
            try {
                Thread.sleep(500); // Pequeña pausa para visualización
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // Restaura el estado de interrupción
            }
        }
    }
}