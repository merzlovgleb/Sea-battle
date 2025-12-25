import java.util.Random;
import java.util.Scanner;

public class SeaBattle {
    // размер поля, кол-во кораблей у человека, у компа, состояние, кто сейчас активный игрок (кто ходит)
    // гнеератор рандома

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

    public static void main(String[] args) {
        Random rand = new Random();

        Scanner scanner = new Scanner(System.in);

        int fieldSize = 0;
        int countShipsHuman = 0;
        int countShipsComputer = 0;
        Player activePlayer = Player.NONE;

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

        for (int i = 0; i < countShipsComputer; i++) {
            int iShip, jShip; // координаты корабля на поле

            do {
                iShip = rand.nextInt(fieldSize);
                jShip = rand.nextInt(fieldSize);
            } while (computerField[iShip][jShip] != Cell.EMPTY);

            computerField[iShip][jShip] = Cell.ALIVE_SHIP;
        }

        for (int i = 0; i < countShipsHuman; i++) {
            int iShip, jShip; // координаты корабля на поле

            do {
                iShip = rand.nextInt(fieldSize);
                jShip = rand.nextInt(fieldSize);
            } while (userField[iShip][jShip] != Cell.EMPTY);

            userField[iShip][jShip] = Cell.ALIVE_SHIP;
        }

        int randNumber = rand.nextInt(10000);

/*if (randNumber % 2 == 0) activePlayer = Player.HUMAN;
        else activePlayer = Player.COMPUTER;
        */

        activePlayer = randNumber % 2 == 0 ? Player.HUMAN : Player.COMPUTER;

        boolean isPlaying = true;

        while (isPlaying) {
            for (int i = 0; i < fieldSize; i++) {
                System.out.println();
            }
            // вывод поля игрока
            /*
            char digit = '9';
            int chislo = '9';
            */

            System.out.println("Поле игрока");
            for (int i = 0; i < fieldSize; i++) {
                for (int j = 0; j < fieldSize; j++) {
                    char symb = (char) ('A' + i);
                    System.out.print("[" + symb + "][" + j + "] = " + userField[i][j].value + " ");
                }
                System.out.println();
            }

            // вывод поля компьютера
            for (int i = 0; i < fieldSize; i++) {
                System.out.print("-");
            }

            System.out.println("Поле компьютера");
            for (int i = 0; i < fieldSize; i++) {
                for (int j = 0; j < fieldSize; j++) {
                    char symb = (char) ('A' + i);
                    System.out.print("[" + symb + "][" + j + "] = " + computerField[i][j].value + " ");
                }
                System.out.println();
            }

            if (activePlayer == Player.HUMAN) {
                int iShoot = rand.nextInt(fieldSize);
                int jShoot = rand.nextInt(fieldSize);

                // промах
                if (computerField[iShoot][jShoot] != Cell.ALIVE_SHIP) {
                    activePlayer = Player.COMPUTER;
                    computerField[iShoot][jShoot] = Cell.MISS;
                } else {
                    computerField[iShoot][jShoot] = Cell.DEAD_SHIP;
                    countShipsComputer--;
                    System.out.println("Ха! компьютер потерял один корабль");
                }
            } else {
                int iShoot = rand.nextInt(fieldSize);
                int jShoot = rand.nextInt(fieldSize);

                // промах
                if (userField[iShoot][jShoot] != Cell.ALIVE_SHIP) {
                    activePlayer = Player.HUMAN;
                    userField[iShoot][jShoot] = Cell.MISS;
                } else {
                    userField[iShoot][jShoot] = Cell.DEAD_SHIP;
                    countShipsHuman--;
                    System.out.println("Ха! Человек потерял один корабль");
                }
            }

            if (countShipsComputer == 0 || countShipsHuman == 0) {
                isPlaying = false;
            }
        }

        System.out.println(activePlayer.value + " победил");
    }
}
