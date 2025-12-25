public class Methods {
    static int sum(int a, int b) {
        return a + b;
    }



    /*
    перегрузка метода - существование двух методов с одинаковым именем, но разным набором параметров
    ЧТО НЕ ВЛИЯЕТ НА СУЩЕСТВОВАНИЕ ПЕРЕГРУЗКИ И КОГДА КОД НЕ ЗАПУСТИТСЯ
    1) одинаковое имя, одинаковое кол-во и тип данных параметров, но разный возвращаемый тип
    static double sum(int a, int b) {
        return a+b;
    } - не заработает

    когда заработает:
    1) одинаковое имя, но разное кол-во параметров
    2) одинаковое имя, одинаковое кол-во параметров, но разные типы данных параметров
     */
    static double sum(double a, double b) {
        return a + b;
    }

    static double sum(double a, double b, double c) {
        return a + b + c;
    }

    static double multiply(double[] numbers) {
        double result = 1;
/*
        for (int i = 0; i < numbers.length; i++) {
            double number = numbers[i];

            result *= number;
        }

        for (double number : numbers) {
            result *= number;
        }*/

        return result;
    }

    static void sayHelloMisha() {
        System.out.println("Hello Misha");
    }

    // найти число в массиве и вывести его индекс. В массиве это число встречается ровно 1 раз
    static void findIndex(int[] array, int number) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == number) {
                System.out.println(i);
                return;
            }
        }
    }

    // найти число в массиве и вернуть его индекс. В массиве это число встречается ровно 1 раз
    // {1,5,10}. number = 10
    static int findAndReturnIndex(int[] array, int number) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == number) {
                return i;
            }
        }

        return -1;
    }

    static String concat(String a, String b) {
        return a + b;
    }

    public static void main(String[] args) {
        /*int a = 2;
        int b = 3;
        int c = a + b;*/

        int c = sum(2, 3);
        int d = sum(7, 15);
        double j = sum(7.67, 2.34);
        System.out.println(j);
        String e = concat("Hello", "World");

        sayHelloMisha();

//        double[] array = new double[]{1, 2, 3, 4, 5, 10};
        double resultOfMultiply = multiply(new double[]{1, 2, 3, 4, 5, 10});

        System.out.println(resultOfMultiply);

        System.out.println(e);
        System.out.println(c);
        System.out.println(d);


//        int e = 7;
//        int j = 15;
//        int d = e + j;
    }
}





