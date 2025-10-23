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


    boolean isbig(){
        return pages > 500;
    }

    boolean maches(String word) {
        String baseSearch = title+autor.name+autor.surname;
        boolean resaulSearch = false;
        for (int i = 0; i < baseSearch.length(); i++) {
            boolean flag = true;
            for (int j = 0; j < word.length(); ++j) {
                int ii = i + j;
                flag = ii <= baseSearch.length() && baseSearch.charAt(ii) == word.charAt(j);
                if (!flag) break;
            }
            if (flag) {
                resaulSearch = flag;
                break;
            }
        }

        return resaulSearch;
    }

    int estimatePrice() {
        return Math.max((int)Math.floor(pages * 3 * Math.sqrt(autor.rating)), 250);
    }
}
