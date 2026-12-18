public class Book extends LibraryItem{

    private String author;
    private int pages;

    public Book(String t , int py , int id ,  String ath , int p)
    {
        super(t , py , id);
        author = ath;
        pages = p;
    }

    //setters
    public void setAuthor(String a)
    {
        author = a;
    }

    public void setPages(int p)
    {
        if(p <= 0) System.out.println("Enter correct pages number");
        else{
            pages = p;
        }
    }

    //getters
    public String getAuthor()
    {
        return author;
    }
    public int getPages()
    {
        return pages;
    }


    @Override
    public boolean isBorrow()
    {
        return (getAvailable() ? false : true);
    }

    @Override
    public String getDetails()
    {
        return "ID: " + getID() + "\n"
                + "Title: " + getTitle() + "\n"
                + "Author: " + getAuthor() + "\n"
                + "Pages: " + getPages() + "\n"
                + "Year: " + getPublishYear() + "\n"
                + "Status: " + (isBorrow() ? "Borrowed" : "Not borrowed");
    }

    private double fee = 3;
    @Override
    public  double calcFee(int dayslate)
    {
        return dayslate > 0 ? dayslate * fee : 0;
    }

}
