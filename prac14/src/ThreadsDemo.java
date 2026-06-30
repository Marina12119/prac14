// 1. Класс NumberTask, выводящий числа от 1 до 5 с задержкой 500 мс
class NumberTask implements Runnable {
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Число: " + i);
                Thread.sleep(500); // Задержка 500 миллисекунд
            }
        } catch (InterruptedException e) {
            System.out.println("Поток чисел был прерван");
        }
    }
}

// 2. Класс LetterTask, выводящий буквы от 'A' до 'E' с задержкой 700 мс
class LetterTask implements Runnable {
    @Override
    public void run() {
        try {
            for (char ch = 'A'; ch <= 'E'; ch++) {
                System.out.println("Буква: " + ch);
                Thread.sleep(700); // Задержка 700 миллисекунд
            }
        } catch (InterruptedException e) {
            System.out.println("Поток букв был прерван");
        }
    }
}

// 3. Главный класс приложения
public class ThreadsDemo {
    public static void main(String[] args) {
        System.out.println("--- Старт главного потока (main) ---");

        // Создаем объекты задач
        NumberTask numberTask = new NumberTask();
        LetterTask letterTask = new LetterTask();

        // Оборачиваем задачи в объекты класса Thread
        Thread thread1 = new Thread(numberTask);
        Thread thread2 = new Thread(letterTask);

        // Запускаем оба потока параллельно
        thread1.start();
        thread2.start();

        System.out.println("--- Главный поток (main) завершил запуск задач ---");
    }
}