import java.util.Scanner;
import java.util.Random;

class Task1 {
    static void run() {
        System.out.println("“Your time is limited,");
        System.out.println("so don’t waste it");
        System.out.println("living someone else’s life”");
        System.out.println("Steve Jobs");
    }
}

class Task2 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите число: ");
        double value = sc.nextDouble();
        System.out.print("Введите процент: ");
        double percent = sc.nextDouble();
        System.out.println(percent + " процентов от " + value + " = " + value * percent / 100.0);
    }
}

class Task3 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите первую цифру: ");
        int a = sc.nextInt();
        System.out.print("Введите вторую цифру: ");
        int b = sc.nextInt();
        System.out.print("Введите третью цифру: ");
        int c = sc.nextInt();

        int number = a * 100 + b * 10 + c;
        System.out.println("Полученное число: " + number);
    }
}

class Task4 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите шестизначное число: ");
        int n = sc.nextInt();

        if (n < 100000 || n > 999999) {
            System.out.println("Число не шестизначное");
            return;
        }

        int d1 = n / 100000;
        int d2 = (n / 10000) % 10;
        int d3 = (n / 1000) % 10;
        int d4 = (n / 100) % 10;
        int d5 = (n / 10) % 10;
        int d6 = n % 10;

        int result = d6 * 100000 + d5 * 10000 + d3 * 1000 + d4 * 100 + d2 * 10 + d1;
        System.out.println("Результат: " + result);
    }
}

class Task5 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите номер месяца (1-12): ");
        int month = sc.nextInt();

        if (month < 1 || month > 12) {
            System.out.println("Месяц должен быть от 1 до 12");
        } else if (month == 12 || month == 1 || month == 2) {
            System.out.println("Зима");
        } else if (month >= 3 && month <= 5) {
            System.out.println("Весна");
        } else if (month >= 6 && month <= 8) {
            System.out.println("Лето");
        } else {
            System.out.println("Осень");
        }
    }
}

class Task6 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите количество метров: ");
        double meters = sc.nextDouble();

        System.out.println("Выберите перевод:");
        System.out.println("1 - мили");
        System.out.println("2 - дюймы");
        System.out.println("3 - ярды");
        System.out.print("Ваш выбор: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> System.out.println(meters + " м = " + meters * 0.000621371 + " миль");
            case 2 -> System.out.println(meters + " м = " + meters * 39.3701 + " дюймов");
            case 3 -> System.out.println(meters + " м = " + meters * 1.09361 + " ярдов");
            default -> System.out.println("Неверный выбор");
        }
    }
}

class Task7 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите начало диапазона: ");
        int a = sc.nextInt();
        System.out.print("Введите конец диапазона: ");
        int b = sc.nextInt();

        if (a > b) {
            int temp = a;
            a = b;
            b = temp;
        }

        System.out.println("Нечётные числа в диапазоне от " + a + " до " + b + ":");
        for (int i = a; i <= b; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}

class Task8 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите начало диапазона: ");
        int from = sc.nextInt();
        System.out.print("Введите конец диапазона: ");
        int to = sc.nextInt();

        if (from > to) {
            int temp = from;
            from = to;
            to = temp;
        }

        for (int i = from; i <= to; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.print(i + "*" + j + " = " + (i * j) + "\t");
            }
            System.out.println();
        }
    }
}

class Task9 {
    static void run() {
        Random rnd = new Random();
        int size = 10;
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = rnd.nextInt(21) - 10;
        }

        System.out.print("Массив: ");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();

        int min = arr[0];
        int max = arr[0];
        int negat = 0;
        int posit = 0;
        int zero = 0;

        for (int v : arr) {
            if (v < min) min = v;
            if (v > max) max = v;
            if (v < 0) negat++;
            else if (v > 0) posit++;
            else zero++;
        }

        System.out.println("Минимальный: " + min);
        System.out.println("Максимальный: " + max);
        System.out.println("Отрицательных: " + negat);
        System.out.println("Положительных: " + posit);
        System.out.println("Нулей: " + zero);
    }
}

class Task10 {
    static void run() {
        Random rnd = new Random();
        int size = 10;
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = rnd.nextInt(21) - 10;
        }

        System.out.print("Исходный массив: ");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();

        int[] even = new int[size];
        int[] odd = new int[size];
        int[] negat = new int[size];
        int[] posit = new int[size];

        int evenCount = 0, oddCount = 0, negCount = 0, posCount = 0;

        for (int v : arr) {
            if (v % 2 == 0) even[evenCount++] = v;
            else odd[oddCount++] = v;

            if (v < 0) negat[negCount++] = v;
            else if (v > 0) posit[posCount++] = v;
        }

        System.out.print("Чётные: ");
        for (int i = 0; i < evenCount; i++) System.out.print(even[i] + " ");
        System.out.println();

        System.out.print("Нечётные: ");
        for (int i = 0; i < oddCount; i++) System.out.print(odd[i] + " ");
        System.out.println();

        System.out.print("Отрицательные: ");
        for (int i = 0; i < negCount; i++) System.out.print(negat[i] + " ");
        System.out.println();

        System.out.print("Положительные: ");
        for (int i = 0; i < posCount; i++) System.out.print(posit[i] + " ");
        System.out.println();
    }
}

class Task11 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите длину линии: ");
        int length = sc.nextInt();
        System.out.print("Введите направление (h - горизонтальная, v - вертикальная): ");
        char dir = sc.next().charAt(0);
        System.out.print("Введите символ: ");
        char symbol = sc.next().charAt(0);

        drawLine(length, dir, symbol);
    }

    public static void drawLine(int length, char direction, char symbol) {
        if (direction == 'h') {
            for (int i = 0; i < length; i++) System.out.print(symbol);
            System.out.println();
        } else if (direction == 'v') {
            for (int i = 0; i < length; i++) System.out.println(symbol);
        } else {
            System.out.println("Направление должно быть h или v");
        }
    }
}

class Task12 {
    static void run() {
        Random rnd = new Random();
        int size = 10;
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = rnd.nextInt(101) - 50;

        System.out.print("Исходный массив: ");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();

        Scanner sc = new Scanner(System.in);
        System.out.print("Выберите сортировку (1 - по возрастанию, 2 - по убыванию): ");
        int choice = sc.nextInt();

        if (choice == 1) {
            sort(arr, true);
        } else if (choice == 2) {
            sort(arr, false);
        } else {
            System.out.println("Неверный выбор");
            return;
        }

        System.out.print("Отсортированный массив: ");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();
    }

    public static void sort(int[] arr, boolean ascending) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                boolean needSwap = ascending ? arr[i] > arr[j] : arr[i] < arr[j];
                if (needSwap) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
}