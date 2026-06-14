package animals;

public class MainAnimal {
    public static void main(String[] args) {

        Cat catBars = new Cat("Барсик", 15);
        Cat catMusya = new Cat("Муся", 5);
        Cat catBob = new Cat("Боб", 25);
        Dog dogTobi = new Dog("Тоби");
        Dog dogFox = new Dog("Фокс");

        catBars.run(150);
        catBars.swim(15);
        System.out.println();
        catMusya.run(200);
        catMusya.swim(1);
        System.out.println();
        catBob.run(250);
        catBob.swim(30);
        System.out.println();
        dogTobi.run(480);
        dogTobi.swim(8);
        System.out.println();
        dogFox.run(505);
        dogFox.swim(30);
        System.out.println();
        System.out.println("Всего животных: " + Animal.getAnimalCount());
        System.out.println("Котов: " + Cat.getCatCount());
        System.out.println("Собак: " + Dog.getDogCount());
        System.out.println();

        Bowl bowl = new Bowl(35);
        System.out.println("В миске " + bowl.getFood() + " еды.");

        Cat[] cats = {
                new Cat("Барсик", 15),
                new Cat("Муся", 10),
                new Cat("Боб", 20)
        };

        for (Cat cat : cats) {
            cat.eat(bowl);
        }

        for (Cat cat : cats) {
            System.out.println(cat.getNameWithType() + " сытый? " + (cat.isNotHungry() ? "Да" : "Нет"));
        }
        System.out.println();

        System.out.println("Остаток еды в миске: " + bowl.getFood());

        bowl.addFood(20);
        System.out.println("Теперь еды в миске: " + bowl.getFood());
    }
}


