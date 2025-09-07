public class BonusMilesService {
    public int calculate(int price) {
        // Рассчитываем количество миль: 1 миля за каждые 20 рублей
        // Дробная часть отбрасывается благодаря целочисленному делению
        return price / 20;
    }
}
