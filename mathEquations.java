package lab03;

// Лабораторна робота №3, варіант 17 (завдання 2, 10, 13).
// лише один public-клас, тому public тільки Lab03.
public class Lab03 {
    public static void main(String[] args) {
        System.out.println("=== Завдання 2 ===");
        Task2.main(args);
        System.out.println();
        System.out.println("=== Завдання 10 ===");
        Task10.main(args);
        System.out.println();
        System.out.println("=== Завдання 13 ===");
        Task13.main(args);
    }
}

// Завдання 2: сума ряду
// sum(i=1..k) ln(-t*i) * cos(sqrt(s * 1/i^2)), де 2 < k <= 25
class Task2 {

    // Точка входу: викликає розрахунок з різними значеннями,
    // як допустимими, так і недопустимими.
    public static void main(String[] args) {
        printResults(-1, 1, 3);
        printResults(-0.5, 2, 10);
        printResults(-2, 0, 25);
        printResults(-10, 100, 5);
        printResults(-1, 1, 2);              // k занадто мале
        printResults(-1, 1, 26);             // k занадто велике
        printResults(-1, 1, 0);              // k занадто мале
        printResults(0, 1, 5);               // t = 0, логарифм не існує
        printResults(1, 1, 5);               // t > 0, логарифм не існує
        printResults(-1, -1, 5);             // s < 0, корінь не існує
        printResults(Double.NaN, 1, 5);      // t не число
        printResults(-1, Double.NaN, 5);     // s не число
    }

    // Обчислює суму ряду.
    // t - параметр ряду, має бути від'ємним;
    // s - параметр ряду, має бути невід'ємним;
    // k - верхня межа суми, 2 < k <= 25.
    // Якщо параметри недопустимі, кидає IllegalArgumentException.
    public static double sum(double t, double s, int k) {
        if (k <= 2 || k > 25) {
            throw new IllegalArgumentException("param k = " + k);
        }
        if (!(t < 0)) {
            throw new IllegalArgumentException("param t = " + t);
        }
        if (!(s >= 0)) {
            throw new IllegalArgumentException("param s = " + s);
        }
        double result = 0;
        for (int i = 1; i <= k; i++) {
            result += Math.log(-t * i) * Math.cos(Math.sqrt(s * 1.0 / ((double) i * i)));
        }
        return result;
    }

    // Допоміжний метод: виводить результат або повідомлення про помилку.
    static void printResults(double t, double s, int k) {
        System.out.print("t:" + t + " s:" + s + " k:" + k + " result:");
        try {
            System.out.println(sum(t, s, k));
        } catch (IllegalArgumentException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
    }
}

// Завдання 10: функція x(t, n)
// якщо t < 0:  x = sum(i=1..n) t^2 * i
// якщо t >= 0: x = sum(i=1..n) sqrt(t * i)
class Task10 {

    public static void main(String[] args) {
        printResults(-2, 1);
        printResults(-2, 5);
        printResults(-0.5, 10);
        printResults(0, 5);
        printResults(1, 1);
        printResults(4, 3);
        printResults(2.5, 100);
        printResults(-1, 0);                          // n < 1
        printResults(1, -3);                          // n < 1
        printResults(Double.NaN, 5);                  // t не число
        printResults(Double.POSITIVE_INFINITY, 5);
    }

    // Обчислює значення функції x(t, n).
    // Якщо n < 1 або t не число, кидає IllegalArgumentException!!!
    public static double x(double t, int n) {
        if (n < 1) {
            throw new IllegalArgumentException("param n = " + n);
        }
        if (Double.isNaN(t)) {
            throw new IllegalArgumentException("argument t = " + t);
        }
        double result = 0;
        if (t < 0) {
            for (int i = 1; i <= n; i++) {
                result += t * t * i;
            }
        } else {
            for (int i = 1; i <= n; i++) {
                result += Math.sqrt(t * i);
            }
        }
        return result;
    }

    // Допоміжний метод: виводить результат або повідомлення про помилку!!!
    static void printResults(double t, int n) {
        System.out.print("t:" + t + " n:" + n + " result:");
        try {
            System.out.println(x(t, n));
        } catch (IllegalArgumentException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
    }
}

// Завдання 13: нескінченна сума (-1)^i / i!, i = 1..нескінченність,
// з заданою точністю eps. Підсумовування закінчується, коли черговий
class Task13 {

    // Точка входу: викликає розрахунок з різними значеннями,
    public static void main(String[] args) {
        printResults(1);
        printResults(0.1);
        printResults(0.001);
        printResults(1e-6);
        printResults(1e-12);
        printResults(Double.MIN_VALUE);
        printResults(0);                 // eps = 0 недопустимо
        printResults(-0.1);              // eps < 0 недопустимо
        printResults(Double.NaN);        // eps не число
        // Точне значення для порівняння: e^(-1) - 1
        System.out.println("exact value: " + (Math.exp(-1) - 1));
    }

    public static double sum(double eps) {
        if (!(eps > 0)) {
            throw new IllegalArgumentException("param eps = " + eps);
        }
        double result = 0;
        double term = -1;   // i = 1: (-1)^1 / 1!
        int i = 1;
        while (Math.abs(term) >= eps) {
            result += term;
            i++;
            term = -term / i;   
        }
        return result;
    }

    // виводить результат або повідомлення про помилку.
    static void printResults(double eps) {
        System.out.print("eps:" + eps + " result:");
        try {
            System.out.println(sum(eps));
        } catch (IllegalArgumentException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
    }
}
