public class Main {

    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Gaming Laptop");
        products[0].setCategory("Electronics");
        products[0].setPrice(550000);

        products[1] = new Product("Mechanical Keyboard", "Accessories", 25000);

        products[2] = new Product();
        products[2].setName("Office Chair");
        products[2].setCategory("Furniture");
        products[2].setPrice(75000);

        products[3] = new Product("Gaming Monitor", "Electronics", 120000);

        products[4] = new Product("Backpack", "Accessories", 18000);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}