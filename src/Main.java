import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    enum Languages {
        ru("Русский"),
        eng("English"),
        fr("French");

        String fullValue;

        Languages(String fullValue) {
            this.fullValue = fullValue;
        }
    }

    public static void main(String[] args) {
        /*
        В массиве хранится информация о росте 25 человек.
        Определить, на сколько рост самого высокого человека превышает рост самого низкого
         */

        int[] array = new int[25];
        Random generator = new Random();

        for (int i = 0; i < array.length; i++) {
            array[i] = generator.nextInt(150, 200);
        }

        int maxHeight = 0;
        int minHeight = 201;

        for (int i = 0; i < array.length; i++) {
            if (maxHeight < array[i]) {
                maxHeight = array[i];
            }
            if (minHeight > array[i]) minHeight = array[i];

//            maxHeight = Math.max(maxHeight, array[i]);
//            minHeight = Math.min(minHeight, array[i]);
        }

        System.out.println("Максимальный рост: " + maxHeight + " минимальный рост: " + minHeight);

        System.out.println(maxHeight - minHeight);

        /*
        Дан массив событий, каждое из которых представлено парой чисел [start, end],
        где start и end обозначают начало и конец события.
        Найдите минимальное количество массивов (ресурсов),
         необходимых для обработки всех событий, при условии,
         что два события не могут использовать один ресурс одновременно, если они перекрываются по времени.

        Input:
        events = [[1,4], [2,5], [7,9], [3,6]]
        events = [[[1,4], [3,6]], [2,5], [7,9], [3,6]]

        int[][] events = {{1, 4}, {2, 5}, {7, 9}, {3, 6}};

        boolean[] used = new boolean[events.length];

        int resourcesCount = 0;

        for (int i = 0; i < events.length; i++) {
            for (int j = 0; j < events.length; j++) {
                if (j == i) continue;

                // границы текущего рассмариваемого ивента не лежат в каком-то другом интервале

                if (!used[j] && (events[i][1] >= events[j][0])) {
                    resourcesCount++;
                    used[j] = true;
                }
            }
//            if (events[i][1] >= events[i+1][0]) resourcesCount++;
        }

        System.out.println(resourcesCount);
        */

        System.out.println(Languages.ru.fullValue);
        System.out.println(Languages.eng);

        Languages[] values = Languages.values();
        for (int i = 0; i < values.length; i++) {
            System.out.println(values[i] + "=" + values[i].fullValue);
        }
    }
}
