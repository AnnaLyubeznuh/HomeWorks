package animals;

public abstract class Animal {
    protected int maxRunDistance;
    protected int maxSwimDistance;
    protected String name;
    private static int animalCount = 0;

    public Animal(int maxRunDistance, int maxSwimDistance, String name) {
        this.maxRunDistance = maxRunDistance;
        this.maxSwimDistance = maxSwimDistance;
        this.name = name;
        animalCount++;
    }

    public void run(int distance) {
        if (distance <= maxRunDistance) {
            System.out.println(getNameWithType() + " пробежал " + distance + " метров.");
        } else {
            System.out.println(getNameWithType() + " не смог пробежать " + distance + " метров, максимум может пробежать " + maxRunDistance + " метров.");
        }
    }

    public void swim(int distance) {
        if (distance <= maxSwimDistance) {
            System.out.println(getNameWithType() + " проплыл " + distance + " метров.");
        } else if (maxSwimDistance > 0) {
            System.out.println(getNameWithType() + " не смог проплыть " + distance + " метров,  максимум может проплыть " + maxSwimDistance + " метров.");
        } else {
            System.out.println(getNameWithType() + " не умеет плавать.");
        }
    }

    public String getNameWithType() {
        return getAnimalTypeName() + " " + name;
    }

    public static int getAnimalCount() {
        return animalCount;
    }

    protected abstract String getAnimalTypeName();
}





