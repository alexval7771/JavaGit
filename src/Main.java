import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Product product = new Product(1, "Cucum124ber", 1006, 10 , true);
        Product product1 = new Product(2, "Toma15ta", 2008, 20 , false);
        Product product2 = new Product(3, "Aot624atb", 3009, 30, true);
        List<Product> products = new ArrayList<>();
        products.add(product);
        products.add(product1);
        products.add(product2);
        ProductRepositoryImple productRepositoryImple = new ProductRepositoryImple(products);
        /*int range = productRepositoryImple.amountByPriceRange(100, 400);*/
        /*int amountNegativePrice = productRepositoryImple.amountNegativePrice();
        System.out.println(amountNegativePrice);*/

       /* List<Product> products1 = productRepositoryImple.ifNegativePrice();
        System.out.println(products1);*/
        /*Product product3 = productRepositoryImple.findByName("Cucumber");
        System.out.println(product3);*/
        /*Product product3 = productRepositoryImple.minProduct();
        System.out.println(product3);*/

       /* int total = productRepositoryImple.amountEndWithA();
        System.out.println(total);*/

        /*List<Product> products1 = productRepositoryImple.reversePrice();
        System.out.println(products1);*/

        /*productRepositoryImple.statisticsProducts();*/

       /* productRepositoryImple.statisricsPrice();*/

        /*List<Product> products1 = productRepositoryImple.ifItsBu();
        System.out.println(products1);*/

        /*Product product3 = productRepositoryImple.productMaxWithReverseName();
        System.out.println(product3.toString());*/

        /*List<Product> products1 = productRepositoryImple.productWithA();
        System.out.println(products1);*/

        /*int total = productRepositoryImple.totalWhereEndAB();
        System.out.println(total);*/

        /*List<Product> products1 = productRepositoryImple.whereThreeNumber();
        System.out.println(products1);
*/

        Product product3 = productRepositoryImple.reversePriceDeleteZero(3);
        System.out.println(product3);
    }
}