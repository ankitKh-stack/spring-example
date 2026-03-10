package self.example.com;

public class bookInfo implements IbookInfo {

    private String bookName;
    private String bookId;

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    @Override
    public String toString() {
        return "bookInfo{" +
                "bookName='" + bookName + '\'' +
                ", bookId='" + bookId + '\'' +
                '}';
    }
}
