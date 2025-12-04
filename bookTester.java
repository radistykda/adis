public class bookTester {
    public static void main(String[] args) {
        book poem = new book();
        poem.display();

        book poetry = new book("Remidies for the broken", 2019, 115.000);
        poetry.display();

        book novel = new book("Before the Coffee Gets Cold", 2015, 190.000);
        novel.display();
    }
}
