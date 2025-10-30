// TODO 3: Створіть інтерфейс Displayable
// Цей інтерфейс описує можливість відображення елемента в таблиці
// Повинен містити один метод:
// - String[] toTableRow() - повертає масив рядків для відображення в таблиці
public interface Displayable {
    String[] toTableRow();
}