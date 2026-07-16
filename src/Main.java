import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        task1(1874);
        System.out.println("Задача 2");
        int diffyear = 2015;
        int currentYear = LocalDate.now().getYear();
        int year = diffyear;
        task2(currentYear, 1);
        System.out.println("Задача 3");
        task3(0);
    }

    public static void printSeparator() {
        //System.out.println("+++++++++++++++++++++++++++++++++");
        System.out.println("----------------------------------------------------------------------");
    }

    public static String answerYear(int year) {
        int remain_4 = year % 4;
        int remain_100 = year % 100;
        String answer = "";
        if (year > 1584 && remain_4 == 0) {
            if (remain_100 != 0) {
                answer = "высокосный";
            } else if (remain_4 == 0 && remain_100 == 0) {
                answer = "высокосный";
            }
        } else {
            answer = "не высокосный";
        }
        return answer;
    }

    public static String answerOS(int clientOS, int year) {
        //int age = 2016;
        String answer = "";
        if (year <= 2015) {
            if (clientOS == 0) {
                answer = "Установите облегченную версию приложения для iOS по ссылке";
            } else {
                answer ="Установите облегченную версию приложения для Android по ссылке";
            }
        } else if (clientOS == 0) {
            answer = "Установите версию приложения для iOS по ссылке";
        } else {
            answer = "Установите версию приложения для Android по ссылке";
        }
        return answer;
    }

    public static String answerBring(int deliveryDistance) {
        String answer = "";
        if (deliveryDistance <= 100) {
            if (deliveryDistance < 20) {
                answer = "доставка занимает сутки";
            } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
                answer = "доставка занимает двое суток";
            } else {
                answer = "доставка занимает трое суток";
            }
        } else {
            answer = "доставки нет";
        }
        return answer;
    }

    //Задача 1
    public static void task1(int year) {
        //int year = 1874;
        System.out.println("Год " + year + " - " + answerYear(year));
        printSeparator();
    }


    //Задача 2
    public static void task2(int year, int clOs) {
        System.out.println("Год " + year + " - " + answerOS(clOs, year));
        printSeparator();
    }

    //Задача 3
    public static void task3(int distance) {
        System.out.println("Для расстояния " + distance + " км - " + answerBring(distance));
        printSeparator();
    }

}                                        