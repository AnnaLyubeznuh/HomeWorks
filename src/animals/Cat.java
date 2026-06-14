package animals;

public class Cat extends Animal {
    private static int catCount = 0;
    private final int appetite;
    private boolean isNotHungry = false;

    public Cat(String name, int appetite) {
        super(200, 0, name);
        this.appetite = appetite;
        catCount++;
    }

    public void eat(Bowl bowl) {
        if (isNotHungry) {
            System.out.println(getNameWithType() + " сыт.");
            return;
        }
        if (bowl.eatFood(appetite)) {
            isNotHungry = true;
            System.out.println(getNameWithType() + " съел " + appetite + " еды и наелся.");
        } else {
            System.out.println(getNameWithType() + " не стал есть, в миске мало еды.");
        }
    }

    public static int getCatCount() {
        return catCount;
    }

    public boolean isNotHungry() {
        return isNotHungry;
    }

    @Override
    protected String getAnimalTypeName() {
        return "Кот";
    }
}
