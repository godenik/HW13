import java.util.*;

public class Delivery {
    public static void main(String[] args) {

        Map<Adress, Integer> costPerAddress = new HashMap<>();
        costPerAddress.put(new Adress("Россия", "Калининград"), 250);
        costPerAddress.put(new Adress("Россия", "Москва"), 120);
        costPerAddress.put(new Adress("Россия", "Краснодар"), 350);
        costPerAddress.put(new Adress("Армения", "Ереван"), 500);
        costPerAddress.put(new Adress("Грузия", "Батуми"), 650);

        Scanner sc = new Scanner(System.in);
        int total = 0;

        Set<String> countries = new HashSet<>();

        while (true) {
            System.out.println("Заполнение нового заказа.");
            System.out.println("Введите страну: ");
            String country = sc.nextLine();

            if (country.equalsIgnoreCase("end")) {
                break;
            }
            System.out.println("Введите город: ");
            String city = sc.nextLine();
            System.out.println("Введите вес: ");
            int weigh = Integer.parseInt(sc.nextLine());

            Adress adress = new Adress(country, city);
                if (costPerAddress.containsKey(adress)) {
                    int price = costPerAddress.get(adress) * weigh;
                    total += price;
                    countries.add(country);

                    System.out.printf("Стоимость доставки составит: %d  руб.\n", price);
                    System.out.printf("Общая сумма всех доставок: %d  руб.\n", total);
                    System.out.printf("Всего оформлено стран для доставки: %d.\n", countries.size());}

                    else {
                    System.out.println("Нет такой доставки!");

                }


        }


    }
}
