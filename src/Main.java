//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BonusMilesService service = new BonusMilesService();

        // Тест из условия задачи
        int price = 10_000;
        int miles = service.calculate(price); // должно получиться 500
        System.out.println("При цене билета " + price + " рублей, начислено миль: " + miles);

        // Дополнительные тесты для проверки
        testVariousPrices(service);
    }

    public static void testVariousPrices(BonusMilesService service) {
        System.out.println("\n=== Дополнительные тесты ===");

        // Массив тестовых значений
        int[] testPrices = {5_000, 1_000, 999, 19, 0, 20, 21, 39, 40, 12345};

        for (int price : testPrices) {
            int miles = service.calculate(price);
            System.out.println("Цена: " + price + " руб. -> Мили: " + miles);
        }
    }
}