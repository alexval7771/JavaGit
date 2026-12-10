import java.util.ArrayList;
import java.util.List;

public class ProductRepositoryImple implements ProductRepository{
    List<Product> products;

    ProductRepositoryImple(List<Product> products) {
        this.products = products;
    }

    /**
     * Данный метод ведет поиск по id продукта
     * @param id id для поиска продукта
     * @return Возвращает найденный продукт
     */
    @Override
    public Product findByID(int id) {
        Product product1 = null;
        for (Product product : products) {
            if (product.getId() == id) {
                product1 = product;
                break;
            }
        }
        return product1;
    }

    /**
     * Этот метод находит самого дорогого продукта
     * @return Возвращает продукт , у которого самая высокая цена
     */
    @Override
    public Product findMax() {
        int priceMax = 0;
        Product productMax = null;
        for (Product product : products) {
            if (product.getPrice() > priceMax) {
                priceMax = product.getPrice();
                productMax = product;
            }
        }
        return productMax;
    }

    /**
     * Данный метод сумирует все цены продуктов
     * @return Возвращает сумму цен продуктов
     */
    @Override
    public int total() {
        int total = 0;
        for (Product product : products) {
            total = total + product.getPrice();
        }
        return total;
    }

    /**
     * Данный метод сумирует цены самого дорогого продукта и самого дешевого
     * @return озвращает суммы цен , самого дорогого и самого дешевого
     */
    @Override
    public int sumMinMax() {
        int min = products.get(0).getPrice();
        int max = 0;
        for (Product product : products) {
            if (product.getPrice() < min) {
                min = product.getPrice();
            }
            if (product.getPrice() > max) {
                max = product.getPrice();
            }
        }
        int total = max + min;
        return total;
    }

    /**
     * Данный метод ищет продукты , которые находятся в диапазоне цен
     * @param from от
     * @param to до
     * @return Возвращает количество продуктов , которыые подходят под условие
     */
    @Override
    public int amountByPriceRange(int from, int to) {
        int total = 0;
        for (Product product : products) {
            if (product.getPrice() > from && product.getPrice() < to) {
                total++;
            }
        }
        return total;
    }

    /**
     * Данный метод ищет продуктов с отрицательной ценой
     * @return Возвращает количество продуктов с отрицательной ценой
     */
    @Override
    public int amountNegativePrice() {
        int total = 0;
        for (Product product : products) {
            if (product.getPrice() < 0) {
                total++;
            }
        }
        return total;
    }

    /**
     * Данный метод преобразует отрицательную цену продукта , в положительную
     * @return Возвращает лист продуктов с преобразованной ценой
     */
    @Override
    public List<Product> ifNegativePrice() {
        List<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (product.getPrice() < 0) {
                product.setPrice(product.getPrice() * -1);
                result.add(product);
            }
        }
        return result;
    }

    /**
     * Данный метод ведет поиск по имени , которое приходит в аргументе
     * @param name to find product
     * @return Возвращает найденный продукт
     */
    @Override
    public Product findByName(String name) {
        Product product1 = null;
        for (Product product : products) {
            if (product.getName() == name) {
                product1 = product;
            }
        }
        return product1;
    }

    /**
     * Данный метод ищет минимальный продукт по цене
     * @return Возвращает минимальный продукт
     */

    @Override
    public Product minProduct() {
        Product productMin = products.get(0);
        int min = products.get(0).getPrice();
        for (Product product : products) {
            if (product.getPrice() < min) {
                min = product.getPrice();
                productMin = product;
            }
        }
        return productMin;
    }

    /**
     * Данный метод проверяет кончается ли слово на букву 'a'
     * @return Количетсво продуктов у которых окончание 'а'
     */
    @Override
    public int amountEndWithA() {
        int total = 0;
        for (Product product : products) {
            if (product.getName().endsWith("a")) {
                total++;
            }
        }
        return total;
    }

    /**
     * Данный метод переворачивает цену у всех продуктов , и возвращает лист измененных
     * @return Лист измененных продуктов
     */
    @Override
    public List<Product> reversePrice() {
        List<Product> products1 = new ArrayList<>();
        if (products.isEmpty()) {
            throw new ProductNotFound("List products is empty");
        }
        for (Product product : products) {
            String price = product.getPrice() + "";
            String empty = "";
            for (int i = price.length()-1; i >=0 ; i--) {
                empty = empty + price.charAt(i);
            }
            product.setPrice(Integer.parseInt(empty));
            products1.add(product);
        }
        return products1;
    }

    @Override
    public List<Product> handleProduct() {
        for (Product product : products) {
            String price = product.getPrice() + "";
            String empty = "";
            for (int i = 0; i < price.length(); i++) {
                if (price.charAt(i) != '1' && price.charAt(i) != '0') {
                    empty = empty + price.charAt(i);
                }
            }
            product.setPrice(Integer.parseInt(empty));
        }
        return products;
    }

    @Override
    public void statisticsProducts() {
        Product productMax = null;
        int max = 0;
        Product productMin = products.get(0);
        int min = products.get(0).getPrice();
        int average = 0;
        for (Product product : products) {
            if (product.getPrice() > max) {
                max = product.getPrice();
                productMax = product;
            }
            if (product.getPrice() < min) {
                min = product.getPrice();
                productMin = product;
            }
            average = average + product.getPrice();
        }
        System.out.println(productMax + " - " + productMin + " - " + average);
    }

    @Override
    public void statisricsPrice() {
        int max = 0;
        int min = products.get(0).getPrice();
        int total = 0;
        for (Product product : products) {
            if (product.getPrice() > max) {
                max = product.getPrice();
            }
            if (product.getPrice() < min) {
                min = product.getPrice();
            }
            total = total + product.getPrice();
        }

        System.out.println("max:" + max + " min:" + min + " average:" + total / products.size() );
    }

    @Override
    public List<Product> minMaxReversePrice() {
        int max = 0;
        int min = products.get(0).getPrice();
        List<Product> maxMinProduct = new ArrayList<>();
        Product maxProduct = null;
        Product minProduct = null;
        for (Product product : products) {
            if (product.getPrice() > max) {
                max = product.getPrice();
                maxProduct = product;
            }

            if (product.getPrice() < min) {
                min = product.getPrice();
                minProduct = product;
            }
        }
        String maxPrice = maxProduct.getPrice() + "";
        String minPrice = minProduct.getPrice() + "";
        String emptyMax = "";
        String emptyMin = "";
            for (int i = maxPrice.length()-1; i >=0 ; i--) {
                emptyMax = emptyMax + maxPrice.charAt(i);
            }
        for (int i = minPrice.length()-1; i >=0 ; i--) {
            emptyMin = emptyMin + minPrice.charAt(i);
        }
        maxProduct.setPrice(Integer.parseInt(emptyMax));
        minProduct.setPrice(Integer.parseInt(emptyMin));
        maxMinProduct.add(maxProduct);
        maxMinProduct.add(minProduct);
        return maxMinProduct;
     }

    @Override
    public List<Product> ifItsBu() {
        List<Product> products1 = new ArrayList<>();
        for (Product product : products) {
            if (product.isBu()) {
                product.setBu(false);
            }
            if (product.getPrice() < 0) {
                product.setPrice(product.getPrice() * -1);
            }
            products1.add(product);
        }
        return products1;
    }

    @Override
    public List<Product> withoutZero() {
        List<Product> products1 = new ArrayList<>();
        for (Product product : products) {
            String price = product.getPrice() + "";
            String without0 = "";
            for (int i = 0; i < price.length(); i++) {
                if (price.charAt(i) != '0') {
                    without0 = without0 + price.charAt(i);
                }
            }
            product.setPrice(Integer.parseInt(without0));
            products1.add(product);
        }
        return products1;
    }

    @Override
    public Product productMaxWithReverseName() {
        Product productMax = null;
        int max = 0;
        for (Product product : products) {
            if (product.getPrice() > max) {
                max = product.getPrice();
                productMax = product;
            }
        }

        String fp = productMax.getName().substring(0, productMax.getName().length() / 2);
        String sp = productMax.getName().substring(productMax.getName().length() / 2);
        String reverse = "";
        for (Product product : products) {
            for (int i = product.getName().length()-1; i >=0 ; i--) {
                reverse = reverse + product.getName().charAt(i);
            }
        }
        productMax.setName(fp + " - " +  reverse + " - " + sp);
        return productMax;
    }

    @Override
    public List<Product> productWithA() {
        List<Product> products1 = new ArrayList<>();
        for (Product product : products) {
            String newName = "";
            for (int i = 0; i < product.getName().length() ; i++) {
                if (product.getName().charAt(i) == 'a') {
                    for (int j = 0; j < product.getName().length(); j++) {
                        newName += 'a';
                    }
                }else {
                    newName += product.getName().charAt(i);
                }
            }
            product.setName(newName);
            products1.add(product);
        }
        return products1;
    }

    @Override
    public int totalWhereEndAB() {
        int total = products.stream()
                .filter(e -> e.getName().startsWith("A"))
                .filter(e -> e.getName().endsWith("b"))
                .mapToInt(e -> e.getPrice())
                .sum();
        return total;
    }

    @Override
    public List<Product> whereThreeNumber() {
        List<Product> products1 = new ArrayList<>();
        for (Product product : products) {
            int count = 0;
            for (int i = 0; i < product.getName().length(); i++) {
                if (Character.isDigit(product.getName().charAt(i))) {
                    count++;
                }
            }
            if (count == 3) {
                products1.add(product);
            }
        }
        return products1;
    }

    @Override
    public Product reversePriceDeleteZero(int id) {
        Product product1 = null;
        for (Product product : products) {
            if (product.getId() == id) {
                product1 = product;
                break;
            }
        }
            String price = product1.getPrice() + "";
            String box = "";
            String box1 = "";
            for (int i = 0; i < price.length(); i++) {
                if (price.charAt(i) == '0') {
                    box = box + "";
                } else {
                    box = box + price.charAt(i);
                }
            }
            for (int i = box.length()-1; i >=0 ; i--) {
                box1 = box1 + box.charAt(i);
            }
            product1.setPrice(Integer.parseInt(box1));
        return product1;
    }
    
}
