package encapsulation;

public class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    //скидка
    public void discount(double percent) {
        if (percent >= 0 && percent <= 100) {
            price = price - (price * percent / 100);
        } else {
            System.out.println("Error: Discount percent must be between 0 and 100.");
        }
    }
}