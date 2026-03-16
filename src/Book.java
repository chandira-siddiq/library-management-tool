
public class Book {

    private String title;
    private String author;
    private int publicationYear;
    private String category;
    private String bookCode;

    public Book(String title, String author, int publicationYear, String category, String bookCode) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.category = category;
        this.bookCode = bookCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBookCode() {
        return bookCode;
    }

    public void setBookCode(String bookCode) {
        this.bookCode = bookCode;
    }

    @Override
    public String toString() {
        return String.format("Title: %s, Author: %s, Year: %d, Category: %s, Book Code: %s",
                title, author, publicationYear, category, bookCode);
    }
}