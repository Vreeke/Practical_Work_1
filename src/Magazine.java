// TODO 11: Створіть клас Magazine, який успадковує LibraryItem
// Додаткові поля:
// - private int issueNumber (номер випуску)
// - private String publisher (видавець)
//
// Що потрібно реалізувати (аналогічно Book):
// 1. Конструктор: public Magazine(String id, String title, int year, int issueNumber, String publisher)
// 2. Метод getType() - поверніть "Журнал"
// 3. Метод toTableRow() - в полі [4] поверніть "Випуск: " + issueNumber + ", Видавець: " + publisher
// В полі [5] використайте "Доступний" : "Орендований"
// 4. Перевизначте matches() - додайте перевірку publisher
// 5. Додайте getters: getIssueNumber() та getPublisher()

public class Magazine extends LibraryItem {
    private int issueNumber;
    private String publisher;

    public Magazine(String id, String title, int year, int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    @Override
    public String getType() {
        return "Журнал";
    }

    @Override
    public String[] toTableRow() {
        String status = available ? "Доступний" : "Орендований";
        String rented = rentedBy != null ? rentedBy : "-";
        return new String[] {
                id,
                getType(),
                title,
                String.valueOf(year),
                "Випуск: " + issueNumber + ", Видавець: " + publisher,
                status,
                rented
        };
    }

    @Override
    public boolean matches(String query) {
        if (query == null) return false;
        return super.matches(query) || (publisher != null && publisher.toLowerCase().contains(query.toLowerCase()));
    }

    public int getIssueNumber() { return issueNumber; }
    public String getPublisher() { return publisher; }
}
