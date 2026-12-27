package org.example;

public class AnimalInfo {

    public static void main(String[] args) {
        Cat catPersik = new Cat("Персик", 200, 0, 'м', 14);
        Cat catMandarinka = new Cat("Мандаринка", 200, 0, 'ж', 26);
        Cat catSnejok = new Cat("Снежок", 200, 0, 'м', 38);
        Cat catOskar = new Cat("Оскар", 200, 0, 'м', 3);
        Cat catZoya = new Cat("Зоя", 200, 0, 'ж', 11);

        Cat[] cats = {catPersik, catMandarinka, catSnejok, catOskar, catZoya};

        Dog dogBruno = new Dog("Бруно", 500, 10, 'М');
        Dog dogCharley = new Dog("Чарли", 500, 10, 'М');
        Dog dogDayse = new Dog("Дейзи", 500, 10, 'Ж');
        Dog dogTor = new Dog("Тор", 500, 10, 'М');
        Dog dogElsa = new Dog("Эльза", 500, 10, 'Ж');

        Bowl bowl = new Bowl(90);

        catMandarinka.runInfo(45);

        catPersik.swimInfo(4);

        dogBruno.swimInfo(4);

        dogDayse.runInfo(456);

        for (Cat cat : cats) {
            cat.eat(bowl);
            if (cat.getSex() == 'м' || cat.getSex() == 'М') {
                System.out.println(cat.getName() + " сыт. Это " + cat.isFool());
            } else if (cat.getSex() == 'ж' || cat.getSex() == 'Ж') {
                System.out.println(cat.getName() + " сыта. Это " + cat.isFool());
            }
        }

        bowl.addFood(50);

        System.out.println("Осталось еды: " + bowl.getFood());

    }
}
