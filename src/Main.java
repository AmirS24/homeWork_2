public class Main {
    public static void main() {
        String peopleOne = permission(20, 23);// Есле человеку > 20, но не < 45лет && температура в деапозоне от -20 до 30= можно гулять.
        String peopleTwo = permission(15, 50);// Тут человеку 15лет, и температура 50, не подходит не под одно условие, по этому выполняется else
        String peopleThree = permission(12, 20);// Тут человеку меньше 20, и температура меньше 28 градусов по второму условию = можно гулять.
        String peopleFour = permission(65, -5);// Тут человеку больше 45, и температура в деапозоне по этому = можно идти гулять
        String peopleFive = permission(33, 48);// Тут опять не подошло не под одно условие, и выполнился последний блок else.
        System.out.println(peopleOne);// 1
        System.out.println(peopleTwo);// 2
        System.out.println(peopleThree);// 3 - Проверяем как по заданию 5 раз.
        System.out.println(peopleFour);// 4
        System.out.println(peopleFive);// 5
        String peopleSix = permission(generationRandomAge(), 10);// Рандомный возраст.
        String peopleSeven = permission(generationRandomAge(), 40);// Ответ зависит от рандома.
        System.out.println(peopleSix + " byRandomGeneration");
        System.out.println(peopleSeven + " byRandomGeneration");

    }

    public static int generationRandomAge() {// рандомайзер через Math.random
        return (int) (Math.random() * 100);// int в () потому что, это синтаксис Java-он как бы говорит,Math.random() быть целым числом. Так как Math.random - само по себе 0.00 - 1.00( то есть может быть 0.453) скобкт в (Math.random) для тог очто бы сначало умножить дол 100, а затем превратить.
    }

    public static String permission(int age, int temperature) {// Наш метод permission.
        if (age >= 20 && age <= 45 && temperature >= -20 && temperature <= 30) { // Условная конструкция.
            return "Можно идти гулять"; // Не просто печатаем через sout, а возвращаем значение в переменную.
        } else if (age < 20 && temperature > 0 && temperature < 28) {
            return "Можно идти гулять";
        } else if (age > 45 && temperature > -10 && temperature < 25) {// Создаем условие
            return "Можно идти гулять";
        } else {// Если ни одно из условий не выполниться, выполниться этот блок.
            return "Оставайся дома";
        }

    }
}// И на последок используем cntrl + alt + l