public class Magazine extends LibraryItem{

    private String publisher;

    public Magazine(String t , int py , int id , String p)
    {
        super(t , py  , id);
        publisher = p;
    }


    public void setPublisher(String publisher)
    {
        this.publisher = publisher;
    }

    public String getPublisher()
    {
        return publisher;
    }

    @Override
    public boolean isBorrow ()
    {
        return (getAvailable() ? false : true);
    }

    @Override
    public String getDetails()
    {
        return "ID: " + getID() + "\n"
                + "Title: " + getTitle() + "\n"
                + "Publisher: " + getPublisher() + "\n"
                + "Year: " + getPublishYear() + "\n"
                + "Status: " + (isBorrow() ? "Borrowed" : "Not borrowed");
    }

    private double fee = 2;
    @Override
    public double calcFee(int dayslate)
    {
        return dayslate > 0 ? dayslate * fee : 0;
    }

}
