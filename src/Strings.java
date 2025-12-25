import java.util.Objects;

public class Strings {

    public static void main(String[] args) {
        String a = "adfsfa"; // 0x7f0c00a0
        a = a + "piska"; // 0x7f0c00a1


        System.out.println(a);

        String b = "adfsfa";
        String c = new String("adfsfa");
        String d = null;
        System.out.println(d);

        System.out.println("Equals: " + (a.equals(b)));
        System.out.println("==: " + (a == b));

        System.out.println("Equals c: " + (a.equals(c)));
        System.out.println("== c: " + (a == c));

        char[] chars = a.toCharArray();

        System.out.println(a.toUpperCase());
        System.out.println(a.toLowerCase());
        System.out.println(a.contains("zopa"));
        a.indexOf("piska");

        System.out.println("abacaba".indexOf("caba"));
        a.charAt(1);
        String[] arr = new String[]{"a", "b", "a", "c", "a", "b", "a"};
//        arr[1];

        String[] titles = new String[]{
                "Применение нейронных сетей для балансировки нагрузки в веб-серверах (Nginx)",
                "выфьвлфывы нейронных сетей в обработке изображений и распознавании образов (на примере распознавания типа самолетов по космическому снимку).",
        };

        String firstElement = titles[0];
        String[] splittedString = titles[0].split(" ");

        StringBuilder newString = new StringBuilder();
        for (int i = 0; i < firstElement.length(); i++) {
            if (firstElement.charAt(i) == 'е') {
                newString.append("Y");
            } else {
                newString.append(firstElement.charAt(i));
            }
        }
        String result = newString.toString();

        System.out.println(newString);


        for (int i = 0; i < splittedString.length; i++) {
            System.out.print(splittedString[i] + "|||| след элемент массива |||||");
        }
        System.out.println();

        for (int i = 0; i < titles.length; i++) {
            String currentTitle = titles[i];

            if (currentTitle.toLowerCase().contains("применение нейронных сетей")) {
                System.out.println(currentTitle);
            }
        }
    }
}
