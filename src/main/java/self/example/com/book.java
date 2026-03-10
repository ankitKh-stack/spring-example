package self.example.com;

public class book {

    IbookInfo bookInfo;

    public void setBookInfo(IbookInfo bookInfo) {
        this.bookInfo = bookInfo;
    }

    public void showBookInfo()
    {
        System.out.println(bookInfo.toString());
    }
}
