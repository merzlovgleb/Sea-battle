import java.util.Random;
import java.util.Scanner;

public class SeaBattleMethods {
    // размер поля, кол-во кораблей у человека, у компа, состояние, кто сейчас активный игрок (кто ходит)
    // гнеератор рандома

    static Random rand = new Random();
    static int fieldSize;
    static Player activePlayer = Player.NONE;
    static int countShipsComputer;
    static int countShipsHuman;

    enum Player {
        HUMAN("Человек"),
        COMPUTER("Компьтер"),
        NONE("Пока не определено");

        String value;

        Player(String value) {
            this.value = value;
        }
    }

    enum Cell {
        ALIVE_SHIP("Ж"),
        DEAD_SHIP("X"),
        MISS("П"),
        EMPTY(".");

        String value;

        Cell(String value) {
            this.value = value;
        }
    }

    static void placeShips(int countShips, Cell[][] playerField) {
        for (int i = 0; i < countShips; i++) {
            int iShip, jShip; // координаты корабля на поле

            do {
                iShip = rand.nextInt(fieldSize);
                jShip = rand.nextInt(fieldSize);
            } while (playerField[iShip][jShip] != Cell.EMPTY);

            playerField[iShip][jShip] = Cell.ALIVE_SHIP;
        }
    }

    static void printField(Cell[][] field) {
        for (int i = 0; i < fieldSize; i++) {
            for (int j = 0; j < fieldSize; j++) {
                char symb = (char) ('A' + i);
                System.out.print("[" + symb + "][" + j + "] = " + field[i][j].value + " ");
            }
            System.out.println();
        }
    }

    static void shoot(Cell[][] field, Player newActivePlayer) {
        int iShoot = rand.nextInt(fieldSize);
        int jShoot = rand.nextInt(fieldSize);

        // промах
        if (field[iShoot][jShoot] != Cell.ALIVE_SHIP) {
            activePlayer = newActivePlayer;
            field[iShoot][jShoot] = Cell.MISS;
        } else {
            field[iShoot][jShoot] = Cell.DEAD_SHIP;

            if (activePlayer == Player.HUMAN)
                countShipsComputer--;
            else
                countShipsHuman--;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите размер поля:");
        fieldSize = scanner.nextInt();

        if (fieldSize < 10) {
            System.out.println("Размер поля должен быть больше 10");
            return;
        }

        countShipsHuman = countShipsComputer = 10;

        Cell[][] userField = new Cell[fieldSize][fieldSize];
        Cell[][] computerField = new Cell[fieldSize][fieldSize];

        for (int i = 0; i < fieldSize; i++) {
            for (int j = 0; j < fieldSize; j++) {
                userField[i][j] = Cell.EMPTY;
                computerField[i][j] = Cell.EMPTY;
            }
        }

        placeShips(countShipsComputer, computerField);
        placeShips(countShipsHuman, userField);

        int randNumber = rand.nextInt(10000);

        activePlayer = randNumber % 2 == 0 ? Player.HUMAN : Player.COMPUTER;

        boolean isPlaying = true;

        while (isPlaying) {
            for (int i = 0; i < fieldSize; i++) {
                System.out.println();
            }

            System.out.println("Поле игрока");
            printField(userField);

            // вывод поля компьютера
            for (int i = 0; i < fieldSize; i++) {
                System.out.print("-");
            }

            System.out.println("Поле компьютера");
            printField(computerField);

            if (activePlayer == Player.HUMAN) {
                shoot(computerField, Player.COMPUTER);

            } else {
                shoot(userField, Player.HUMAN);
            }

            if (countShipsComputer == 0 || countShipsHuman == 0) {
                isPlaying = false;
            }
        }

        System.out.println(activePlayer.value + " победил");
    }
}

