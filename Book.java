public class Book {
    String title;
    int releaseYear;
    Autor autor;
    int pages;

    Book(String title, int releaseYear, Autor autor, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.autor = autor;
        this.pages = pages;
    }


    boolean isBig() {
        return pages > 500;
    }

    boolean matches(String word) {
        return title.contains(word) || autor.name.contains(word) || autor.surname.contains(word);
    }

    int estimatePrice() {
        return Math.max((int) Math.floor(pages * 3 * Math.sqrt(autor.rating)), 250);
    }
}
