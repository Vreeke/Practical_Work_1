// TODO 12: Створіть клас DVD, який успадковує LibraryItem
// Додаткові поля:
// - private String director (режисер)
// - private int duration (тривалість в хвилинах)
//
// Що потрібно реалізувати (аналогічно Book):
// 1. Конструктор: public DVD(String id, String title, int year, String director, int duration)
// 2. Метод getType() - поверніть "DVD"
// 3. Метод toTableRow() - в полі [4] поверніть "Режисер: " + director + ", Тривалість: " + duration + " хв"
// В полі [5] використайте "Доступний" : "Орендований"
// 4. Перевизначте matches() - додайте перевірку director
// 5. Додайте getters: getDirector() та getDuration()

public class DVD extends LibraryItem {
    private String director;
    private int duration;

    public DVD(String id, String title, int year, String director, int duration) {
        super(id, title, year);
        this.director = director;
        this.duration = duration;
    }

    @Override
    public String getType() {
        return "DVD";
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
                "Режисер: " + director + ", Тривалість: " + duration + " хв",
                status,
                rented
        };
    }

    @Override
    public boolean matches(String query) {
        if (query == null) return false;
        return super.matches(query) || (director != null && director.toLowerCase().contains(query.toLowerCase()));
    }

    public String getDirector() { return director; }
    public int getDuration() { return duration; }
}