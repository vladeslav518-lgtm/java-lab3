
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // =======================
        // ЗАДАНИЕ 1
        // =======================
        System.out.print("Задание 1. Введите число от 1 до 7: ");
        int day = sc.nextInt();

        switch (day) {
            case 1 -> System.out.println("Понедельник");
            case 2 -> System.out.println("Вторник");
            case 3 -> System.out.println("Среда");
            case 4 -> System.out.println("Четверг");
            case 5 -> System.out.println("Пятница");
            case 6 -> System.out.println("Суббота");
            case 7 -> System.out.println("Воскресенье");
            default -> System.out.println("Некорректное значение");
        }

        // =======================
        // ЗАДАНИЕ 2
        // =======================
        sc.nextLine();
        System.out.print("\nЗадание 2. Введите день недели: ");
        String dayName = sc.nextLine().toLowerCase();

        switch (dayName) {
            case "понедельник" -> System.out.println(1);
            case "вторник" -> System.out.println(2);
            case "среда" -> System.out.println(3);
            case "четверг" -> System.out.println(4);
            case "пятница" -> System.out.println(5);
            case "суббота" -> System.out.println(6);
            case "воскресенье" -> System.out.println(7);
            default -> System.out.println("Такого дня нет");
        }

        // =======================
        // ЗАДАНИЕ 3
        // =======================
        System.out.print("\nЗадание 3. Количество чисел Фибоначчи: ");
        int n = sc.nextInt();

        int a = 1, b = 1;
        System.out.print("Последовательность: ");
        if (n >= 1) System.out.print(a + " ");
        if (n >= 2) System.out.print(b + " ");

        for (int i = 3; i <= n; i++) {
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
        System.out.println();

        // =======================
        // ЗАДАНИЕ 4
        // =======================
        System.out.print("\nЗадание 4. Введите два числа: ");
        int x = sc.nextInt();
        int y = sc.nextInt();

        int min = Math.min(x, y);
        int max = Math.max(x, y);

        for (int i = min; i <= max; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // =======================
        // ЗАДАНИЕ 5
        // =======================
        System.out.print("\nЗадание 5. Количество чисел: ");
        int count = sc.nextInt();

        int sum = 0;
        int num = 1;
        int found = 0;

        while (found < count) {
            if (num % 5 == 2 || num % 3 == 1) {
                System.out.print(num + " ");
                sum += num;
                found++;
            }
            num++;
        }
        System.out.println("\nСумма = " + sum);

        // =======================
        // ЗАДАНИЕ 6
        // =======================
        System.out.print("\nЗадание 6. Размер массива: ");
        int size = sc.nextInt();

        if (size > 0) {
            int[] arr = new int[size];
            int value = 2;

            for (int i = 0; i < size; i++) {
                arr[i] = value;
                value += 5;
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        } else {
            System.out.println("Ошибка ввода");
        }

        // =======================
        // ЗАДАНИЕ 7
        // =======================
        char[] chars = new char[10];
        char ch = 'a'; // латиница, стабильно работает

        for (int i = 0; i < chars.length; i++) {
            chars[i] = ch;
            ch += 2;
        }

        System.out.print("Прямой порядок: ");
        for (char c : chars) System.out.print(c + " ");

        System.out.print("\nОбратный порядок: ");
        for (int i = chars.length - 1; i >= 0; i--) {
            System.out.print(chars[i] + " ");
        }
        System.out.println();

        // =======================
        // ЗАДАНИЕ 8
        // =======================
        char[] consonants = new char[10];
        int idx = 0;   // <-- другое имя

        for (char c = 'A'; c <= 'Z' && idx < consonants.length; c++) {
            if ("AEIOU".indexOf(c) == -1) {
                consonants[idx++] = c;
            }
        }

        for (char c : consonants) System.out.print(c + " ");
        System.out.println();

        // =======================
        // ЗАДАНИЕ 9
        // =======================
        Random r = new Random();
        int[] nums = new int[10];

        System.out.print("Массив: ");
        for (int i = 0; i < nums.length; i++) {
            nums[i] = r.nextInt(20);
            System.out.print(nums[i] + " ");
        }

        int minVal = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < minVal) {
                minVal = nums[i];
            }
        }

        System.out.println("\nМинимальное значение: " + minVal);
        System.out.print("Индексы: ");
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == minVal) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        // =======================
        // ЗАДАНИЕ 10
        // =======================
        int[] sortArr = new int[10];
        Random rnd = new Random();

        System.out.print("Исходный массив: ");
        for (int i = 0; i < sortArr.length; i++) {
            sortArr[i] = rnd.nextInt(100);
            System.out.print(sortArr[i] + " ");
        }

        for (int i = 0; i < sortArr.length - 1; i++) {
            for (int j = i + 1; j < sortArr.length; j++) {
                if (sortArr[i] < sortArr[j]) {
                    int temp = sortArr[i];
                    sortArr[i] = sortArr[j];
                    sortArr[j] = temp;
                }
            }
        }

        System.out.print("\nПосле сортировки: ");
        for (int i = 0; i < sortArr.length; i++) {
            System.out.print(sortArr[i] + " ");
        }
        System.out.println();

        // =======================
        // TIMUS 1197 — Lonesome Knight
        // =======================
        System.out.print("\nTimus 1197. Количество позиций: ");
        int tests = sc.nextInt();
        sc.nextLine();

        int[] dx = {1, 2, 2, 1, -1, -2, -2, -1};
        int[] dy = {2, 1, -1, -2, -2, -1, 1, 2};

        for (int i = 0; i < tests; i++) {
            String pos = sc.nextLine();
            int px = pos.charAt(0) - 'a';
            int py = pos.charAt(1) - '1';

            int moves = 0;
            for (int j = 0; j < 8; j++) {
                int nx = px + dx[j];
                int ny = py + dy[j];
                if (nx >= 0 && nx < 8 && ny >= 0 && ny < 8) {
                    moves++;
                }
            }
            System.out.println(moves);
        }

        // =======================
        // TIMUS 1068 — Sum
        // =======================
        System.out.print("\nTimus 1068. Введите N: ");
        int N = sc.nextInt();

        int result = 0;
        if (N >= 1) {
            for (int i = 1; i <= N; i++) result += i;
        } else {
            for (int i = N; i <= 1; i++) result += i;
        }

        System.out.println("Сумма = " + result);
    }
}



