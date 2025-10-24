class Main {
    void main() {
        Book firstBook = new Book("Война и Мир",
                1869,
                new Autor("Лев", "Толстой", (short) 6),
                1360);
        Book secondBook = new Book("Прощай, оружие!",
                1929,
                new Autor("Эрнест", "Хеменгуэй", (short) 5),
                280);

        System.out.println(firstBook.isBig());
        System.out.println(firstBook.title + " стоит примерно " + firstBook.estimatePrice() + "руб.");
        System.out.println(firstBook.matches("оружие"));

        System.out.println(secondBook.isBig());
        System.out.println(secondBook.title + " стоит примерно " + secondBook.estimatePrice() + "руб.");
        System.out.println(secondBook.matches("мир"));

    }
}
