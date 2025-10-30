// TODO 10: Створіть клас Book, який успадковує LibraryItem
// Додаткові поля:
// - private String author (автор книги)
// - private int pages (кількість сторінок)
//
// Що потрібно реалізувати:
// 1. Конструктор: public Book(String id, String title, int year, String author, int pages)
// - Викличте конструктор батьківського класу: super(id, title, year)
// - Ініціалізуйте поля author та pages
//
// 2. Метод getType() - поверніть рядок "Книга"
//
// 3. Метод toTableRow() - поверніть масив String[] з 7 елементів:
// [0] - id
// [1] - getType()
// [2] - title
// [3] - year (перетворений в String)
// [4] - "Автор: " + author + ", Сторінок: " + pages
// [5] - available ? "Доступна" : "Орендована"
// [6] - rentedBy != null ? rentedBy : "-"
//
// 4. Перевизначте метод matches() - викличте super.matches(query) і додайте перевірку author
// Приклад: return super.matches(query) || author.toLowerCase().contains(query.toLowerCase());
//
// 5. Додайте getters: getAuthor() та getPages()

public class Book extends LibraryItem {
    private String author;
    private int pages;

    public Book(String id, String title, int year, String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    @Override
    public String getType() {
        return "Книга";
    }

    @Override
    public String[] toTableRow() {
        String status = available ? "Доступна" : "Орендована";
        String rented = rentedBy != null ? rentedBy : "-";
        return new String[] {
                id,
                getType(),
                title,
                String.valueOf(year),
                "Автор: " + author + ", Сторінок: " + pages,
                status,
                rented
        };
    }

    @Override
    public boolean matches(String query) {
        if (query == null) return false;
        return super.matches(query) || (author != null && author.toLowerCase().contains(query.toLowerCase()));
    }

    public String getAuthor() { return author; }
    public int getPages() { return pages; }
}