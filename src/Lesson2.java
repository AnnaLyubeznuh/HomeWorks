class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];
        products[0] = new Product("Samsung S24 Ultra", "25.02.2024", "SamsungCore", "South Korea", 100000, true);
        products[1] = new Product("Samsung S25 Ultra", "25.02.2024", "SamsungCore", "South Korea", 100000, false);
        products[2] = new Product("iPhone 17 Pro Max", "14.11.2024", "Apple", "USA", 130000, false);
        products[3] = new Product("Pixel 10 Pro", "14.05.2023", "Google", "USA", 900000, true);
        products[4] = new Product("11 Pro Max", "12.09.2022", "Xiaomi", "China", 50000, false);

        for (Product product : products) {
            product.displayInfo();
            System.out.println();
        }

        Park park = new Park();
        park.printInfo();

    }
}

class Product {

    private String name;
    private String productionDate;
    private String manufacturer;
    private String countryOrigin;
    private long price;
    private boolean isBooking;

    public Product(String name, String productionDate, String manufacturer, String countryOrigin, long price, boolean isBooking) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.countryOrigin = countryOrigin;
        this.price = price;
        this.isBooking = isBooking;
    }

    public void displayInfo() {
        System.out.println("Название: " + name);
        System.out.println("Дата производства: " + productionDate);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + countryOrigin);
        System.out.println("Цена: " + price + "руб.");
        System.out.println("Состояние бронирования покупателем: " + (isBooking ? "Забронирован" : "Не забронирован"));
    }
}

class Park {
    class Attraction {
        private String name;
        private String timeWork;
        private long price;

        public Attraction(String name, String timeWork, long price) {
            this.name = name;
            this.timeWork = timeWork;
            this.price = price;
        }
    }

    public Park() {
        attractions[0] = new Attraction("Boolochka", "10:00 - 20:00", 1200);
        attractions[1] = new Attraction("Koshka", "10:00 - 20:00", 1500);
        attractions[2] = new Attraction("Rakooshka", "10:00 - 20:00", 500);
    }

    Attraction[] attractions = new Attraction[3];

    void printInfo() {

        for (int i = 0; i < attractions.length; i++) {
            Attraction attraction = attractions[i];
            System.out.println(attraction.name);
            System.out.println(attraction.timeWork);
            System.out.println(attraction.price);
            System.out.println();
        }
    }
}

