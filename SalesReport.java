package reports;

public class SalesReport implements IReport {
    @Override
    public String generate() {
        // Здесь могут быть реальные данные — пока фиктивные
        return "Отчёт по продажам: [данные: id=101, дата=2025-10-01, сумма=120000 KZT; id=102, дата=2025-10-05, сумма=90000 KZT]";
    }
}
