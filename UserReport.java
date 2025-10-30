package reports;

public class UserReport implements IReport {
    @Override
    public String generate() {
        return "Отчёт по пользователям: [u001: active; u002: blocked; u003: pending]";
    }
}
