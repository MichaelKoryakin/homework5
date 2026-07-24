import javax.sound.midi.Soundbank;

public class Main {
    public static void main(String[] args) {
        // ----------- Задача 1 -----------
        int clientOS = 1; // 0 — iOS, 1 — Android
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }

        System.out.println(); // пустая строка для разделения вывода

        // ----------- Задача 2 -----------
        int clientDeviceYear = 2012;
        if (clientDeviceYear < 2015 && clientOS == 0) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientDeviceYear >= 2015 && clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientDeviceYear < 2015 && clientOS == 1) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientDeviceYear >= 2015 && clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }

        System.out.println();

        // ---------- Задача 3 ----------
        int year = 2024;
        if (year > 1584 && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }

        System.out.println();

        // ----------- Задача 4 ----------
        int deliveryDistance = 61; // можно менять число для проверки работоспособности кода
        int days;
        if (deliveryDistance <= 20) {
            days = 1;
        } else if (deliveryDistance <= 60) {
            days = 2;
        } else if (deliveryDistance <= 100) {
            days = 3;
        } else {
            days = -1;
        }

        if (days > 0) {
            System.out.println("Потребуется дней: " + days);
        } else {
            System.out.println("Доставка не осуществляется на такое расстояние");
        }
        System.out.println();

        // --------- Задача 5 ---------
        int monthNumber = 7; // Меняем число для проверки кода
        switch (monthNumber) {
            case 12:
            case 1:
            case 2:
                System.out.println("Сейчас сезон зимы");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Сейчас сезон весны");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Сейчас сезон лета");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Сейчас сезон осени");
                break;
            default:
                System.out.println("Такого месяца не существует");
                break;
            // -------- Закончено --------
        }
    }
}


